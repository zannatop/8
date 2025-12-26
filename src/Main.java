import java.io.*;
import java.net.*;
import java.nio.channels.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== МОЯ ПРОГРАММА ДЛЯ СКАЧИВАНИЯ МУЗЫКИ ===");

        // Файл со списком ссылок
        String linksFile = "links.txt";
        // Папка для сохранения музыки
        String saveFolder = "my_music/";

        // Создаем файл с ссылками, если его нет
        prepareLinksFile(linksFile);
        // Создаем папку для музыки
        prepareSaveFolder(saveFolder);

        // Получаем список ссылок из файла
        List<String> musicLinks = readLinksFromFile(linksFile);

        // Скачиваем каждый файл
        for (int i = 0; i < musicLinks.size(); i++) {
            String currentLink = musicLinks.get(i);
            System.out.println("Скачиваю трек " + (i + 1) + " из " + musicLinks.size());

            String fileName = saveFolder + "song_" + (i + 1) + ".mp3";
            downloadMusicFile(currentLink, fileName);
        }

        System.out.println("=== ВСЕ ТРЕКИ СКАЧАНЫ ===");
    }

    // Подготавливаем файл со ссылками
    private static void prepareLinksFile(String fileName) {
        File file = new File(fileName);
        if (!file.exists()) {
            try {
                PrintWriter writer = new PrintWriter(new FileWriter(fileName));
                writer.println("# Вот примеры ссылок на музыку:");
                writer.println("https://www.sample-videos.com/audio/mp3/wave.mp3");
                writer.println("https://assets.mixkit.co/music/preview/mixkit-tech-house-vibes-130.mp3");
                writer.println("https://download.samplelib.com/mp3/sample-3s.mp3");
                writer.close();
                System.out.println("Создан файл с примерами ссылок: " + fileName);
            } catch (IOException e) {
                System.out.println("Не получилось создать файл: " + e.getMessage());
            }
        }
    }

    // Создаем папку для сохранения
    private static void prepareSaveFolder(String folderName) {
        File folder = new File(folderName);
        if (!folder.exists()) {
            folder.mkdirs();
            System.out.println("Создана папка для музыки: " + folderName);
        }
    }

    // Читаем ссылки из файла
    private static List<String> readLinksFromFile(String fileName) {
        List<String> links = new ArrayList<>();

        try {
            Scanner scanner = new Scanner(new File(fileName));

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                // Пропускаем пустые строки и комментарии
                if (!line.isEmpty() && !line.startsWith("#")) {
                    links.add(line);
                }
            }
            scanner.close();

            System.out.println("Нашла " + links.size() + " ссылок в файле");

        } catch (FileNotFoundException e) {
            System.out.println("Файл " + fileName + " не найден");
        }

        return links;
    }

    // Скачиваем один музыкальный файл
    private static void downloadMusicFile(String urlAddress, String saveLocation) {
        try {
            System.out.println("Сохраняю в: " + saveLocation);

            URL musicUrl = new URL(urlAddress);
            ReadableByteChannel inputChannel = Channels.newChannel(musicUrl.openStream());
            FileOutputStream outputFile = new FileOutputStream(saveLocation);

            outputFile.getChannel().transferFrom(inputChannel, 0, Long.MAX_VALUE);

            outputFile.close();
            inputChannel.close();

            System.out.println("Успешно скачан: " + saveLocation);

        } catch (Exception e) {
            System.out.println("Ошибка при скачивании " + saveLocation + ": " + e.getMessage());
        }
    }
}