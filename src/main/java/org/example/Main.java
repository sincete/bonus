package org.example;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try (FileWriter fw = new FileWriter("sample_output.txt")) {

            String pattern = "aba";

            String shortText = "ababa";
            List<Integer> r1 = KMP.search(shortText, pattern);
            fw.write("Short test: " + r1 + "\n");

            String mediumText = "ababcababaabaabaababaababababaabbaba";
            List<Integer> r2 = KMP.search(mediumText, pattern);
            fw.write("Medium test: " + r2 + "\n");

            StringBuilder sb = new StringBuilder();
            String base = "abacaba";
            for (int i = 0; i < 2000; i++) {
                sb.append(base);
                if (i % 100 == 0) sb.append("aba");
            }
            String longText = sb.toString();

            long start = System.nanoTime();
            List<Integer> r3 = KMP.search(longText, pattern);
            long end = System.nanoTime();
            fw.write("Long test occurrences: " + r3.size() + "\n");
            fw.write("Time: " + ((end - start) / 1_000_000.0) + " ms\n");

            System.out.println("Sample output generated in sample_output.txt");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
