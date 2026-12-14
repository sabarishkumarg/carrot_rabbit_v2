
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        char[][] a = new char[n][m];

        for (int i = 0; i < n; i++) {
            a[i] = sc.next().toCharArray();
        }

        int sr = sc.nextInt();
        int scol = sc.nextInt();
        int er = sc.nextInt();
        int ecol = sc.nextInt();

        boolean[][] visited = new boolean[n][m];

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        Queue<int[]> q = new LinkedList<>();

        q.add(new int[]{sr, scol, 0});
        visited[sr][scol] = true;

        while (!q.isEmpty()) {
            int[] curr = q.poll();

            int r = curr[0];
            int c = curr[1];
            int count = curr[2];

            if (r == er && c == ecol) {
                System.out.println(count);
                return;
            }

            for (int k = 0; k < 4; k++) {
                int nr = r + dr[k];
                int nc = c + dc[k];

                if (nr >= 0 && nr < n &&
                    nc >= 0 && nc < m &&
                    a[nr][nc] == '0' &&
                    !visited[nr][nc]) {

                    visited[nr][nc] = true;
                    q.add(new int[]{nr, nc, count + 1});
                }
            }
        }

        System.out.println(-1);
    }
}
