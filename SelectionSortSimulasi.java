import java.util.Arrays;

public class SelectionSortSimulasi {
    public static void main(String[] args) {

        int[] data = {20, 15, 90, 13, 26};

        System.out.println("Awal : " + Arrays.toString(data));

        for (int i = 0; i < data.length - 1; i++) {

            int minIndex = i;

            // mencari index nilai terkecil
            for (int j = i + 1; j < data.length; j++) {
                if (data[j] < data[minIndex]) {
                    minIndex = j;
                }
            }

            // proses pertukaran (swap)
            int temp = data[i];
            data[i] = data[minIndex];
            data[minIndex] = temp;

            // menampilkan hasil setiap tahap
            System.out.println("Iterasi " + (i + 1) + " : " + Arrays.toString(data));
        }
    }
}