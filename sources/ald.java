// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class ald {
    public static final byte[] a = {0, 0, 0, 0, 16, 0, Byte.MIN_VALUE, 0, 0, -86, 0, 56, -101, 113};
    public static final byte[] b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    public static boolean a(lb3 lb3Var) {
        b08 b08Var = new b08(8);
        int i = dzc.a(lb3Var, b08Var).a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        lb3Var.d(b08Var.a, 0, 4, false);
        b08Var.N(0);
        int m = b08Var.m();
        if (m == 1463899717) {
            return true;
        }
        bid.c("WavHeaderReader", "Unsupported form type: " + m);
        return false;
    }

    public static dzc b(int i, lb3 lb3Var, b08 b08Var) {
        dzc a2 = dzc.a(lb3Var, b08Var);
        while (true) {
            int i2 = a2.a;
            if (i2 == i) {
                return a2;
            }
            b00.p(i2, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
            long j = a2.b;
            long j2 = 8 + j;
            if (j % 2 != 0) {
                j2 = 9 + j;
            }
            if (j2 > 2147483647L) {
                throw e08.d("Chunk is too large (~2GB+) to skip; id: " + i2);
            }
            lb3Var.m((int) j2, false);
            a2 = dzc.a(lb3Var, b08Var);
        }
    }
}
