// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class eof {
    public static final byte[] a = {0, 0, 0, 0, 16, 0, Byte.MIN_VALUE, 0, 0, -86, 0, 56, -101, 113};
    public static final byte[] b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    public static boolean a(og3 og3Var) {
        td8 td8Var = new td8(8);
        int i = z1f.a(og3Var, td8Var).a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        og3Var.e(td8Var.a, 0, 4, false);
        td8Var.N(0);
        int m = td8Var.m();
        if (m == 1463899717) {
            return true;
        }
        flf.d("WavHeaderReader", "Unsupported form type: " + m);
        return false;
    }

    public static z1f b(int i, og3 og3Var, td8 td8Var) {
        z1f a2 = z1f.a(og3Var, td8Var);
        while (true) {
            int i2 = a2.a;
            if (i2 == i) {
                return a2;
            }
            g09.q(i2, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
            long j = a2.b;
            long j2 = 8 + j;
            if (j % 2 != 0) {
                j2 = 9 + j;
            }
            if (j2 > 2147483647L) {
                throw wd8.d("Chunk is too large (~2GB+) to skip; id: " + i2);
            }
            og3Var.j((int) j2, false);
            a2 = z1f.a(og3Var, td8Var);
        }
    }
}
