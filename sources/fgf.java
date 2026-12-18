// default package

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class fgf {
    public static long[] a(RandomAccessFile randomAccessFile, long j, long j2, String str) {
        long[] c;
        int b = b(str);
        int i = 0;
        while (8 + j <= j2) {
            int i2 = i + 1;
            if (i >= 4096 || (c = c(randomAccessFile, j, j2)) == null) {
                return null;
            }
            if (c[2] == b) {
                return c;
            }
            i = i2;
            j = c[1];
        }
        return null;
    }

    public static int b(String str) {
        return (str.charAt(0) << 24) | (str.charAt(1) << 16) | (str.charAt(2) << '\b') | str.charAt(3);
    }

    public static long[] c(RandomAccessFile randomAccessFile, long j, long j2) {
        randomAccessFile.seek(j);
        long readInt = randomAccessFile.readInt() & 4294967295L;
        int readInt2 = randomAccessFile.readInt();
        long j3 = 8 + j;
        if (readInt == 1) {
            j3 = j + 16;
            if (j3 > j2) {
                return null;
            }
            readInt = randomAccessFile.readLong();
        } else if (readInt == 0) {
            readInt = j2 - j;
        }
        if (readInt < j3 - j) {
            return null;
        }
        long j4 = j + readInt;
        if (j4 <= j2) {
            return new long[]{j3, j4, readInt2};
        }
        return null;
    }

    public static long[] d(File file) {
        long[] c;
        long[] e;
        if (file != null && file.exists()) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
                try {
                    long[] a = a(randomAccessFile, 0L, randomAccessFile.length(), "moov");
                    if (a != null) {
                        long j = a[0];
                        long j2 = a[1];
                        int i = 0;
                        while (8 + j <= j2) {
                            int i2 = i + 1;
                            if (i >= 4096 || (c = c(randomAccessFile, j, j2)) == null) {
                                break;
                            }
                            if (c[2] == b("trak") && (e = e(randomAccessFile, c[0], c[1])) != null) {
                                randomAccessFile.close();
                                return e;
                            }
                            j = c[1];
                            i = i2;
                        }
                    }
                    randomAccessFile.close();
                    return null;
                } finally {
                }
            } catch (IOException unused) {
            }
        }
        return null;
    }

    public static long[] e(RandomAccessFile randomAccessFile, long j, long j2) {
        long[] a = a(randomAccessFile, j, j2, "mdia");
        if (a == null) {
            return null;
        }
        long[] a2 = a(randomAccessFile, a[0], a[1], "hdlr");
        long[] a3 = a(randomAccessFile, a[0], a[1], "mdhd");
        if (a2 == null || a3 == null) {
            return null;
        }
        long j3 = a2[1];
        long j4 = a2[0];
        if (j3 - j4 < 12 || a3[1] - a3[0] < 24) {
            return null;
        }
        randomAccessFile.seek(j4 + 8);
        if (randomAccessFile.readInt() != b("vide")) {
            return null;
        }
        randomAccessFile.seek(a3[0]);
        int readInt = randomAccessFile.readInt() >>> 24;
        if (readInt == 1 && a3[1] - a3[0] < 32) {
            return null;
        }
        randomAccessFile.seek(a3[0] + (readInt == 1 ? 20 : 12));
        int readInt2 = randomAccessFile.readInt();
        if (readInt2 <= 0) {
            return null;
        }
        long readLong = readInt == 1 ? randomAccessFile.readLong() : randomAccessFile.readInt() & 4294967295L;
        long j5 = 0;
        if (readLong > 0 && readLong < 9223372036854775L) {
            j5 = (readLong * 1000) / readInt2;
        }
        return new long[]{readInt2, j5};
    }
}
