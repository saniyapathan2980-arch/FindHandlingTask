import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileTasks {

    public static void main(String[] args) {
        readUsingBufferedReader();
        countFileData();
    }

    // TASK 2 – Read file using BufferedReader
    static void readUsingBufferedReader() {
        System.out.println("----- Reading File -----");

        try {
            BufferedReader br = new BufferedReader(new FileReader("sample.txt"));
            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();
        } catch (IOException e) {
            System.out.println("Error while reading file");
        }
    }

    // TASK 3 – Count lines, words, characters
    static void countFileData() {
        int lines = 0;
        int words = 0;
        int characters = 0;

        try {
            BufferedReader br = new BufferedReader(new FileReader("sample.txt"));
            String line;

            while ((line = br.readLine()) != null) {
                lines++;
                characters += line.length();
                words += line.split(" ").length;
            }

            br.close();

            System.out.println("\n----- File Count -----");
            System.out.println("Lines: " + lines);
            System.out.println("Words: " + words);
            System.out.println("Characters: " + characters);

        } catch (IOException e) {
            System.out.println("Error while counting file data");
        }
    }
}