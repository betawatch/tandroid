// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class rjg {
    public static final byte[] a = {0, 0, 0, 0, 16, 0, Byte.MIN_VALUE, 0, 0, -86, 0, 56, -101, 113};
    public static final byte[] b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    public static boolean a(td3 td3Var) {
        r88 r88Var = new r88(8);
        int i = uxf.a(td3Var, r88Var).a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        td3Var.i(r88Var.a, 0, 4, false);
        r88Var.N(0);
        int m = r88Var.m();
        if (m == 1463899717) {
            return true;
        }
        tgg.d("WavHeaderReader", "Unsupported form type: " + m);
        return false;
    }

    public static uxf b(int i, td3 td3Var, r88 r88Var) {
        uxf a2 = uxf.a(td3Var, r88Var);
        while (true) {
            int i2 = a2.a;
            if (i2 == i) {
                return a2;
            }
            nu8.q(i2, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
            long j = a2.b;
            long j2 = 8 + j;
            if (j % 2 != 0) {
                j2 = 9 + j;
            }
            if (j2 > 2147483647L) {
                throw u88.d("Chunk is too large (~2GB+) to skip; id: " + i2);
            }
            td3Var.h((int) j2, false);
            a2 = uxf.a(td3Var, r88Var);
        }
    }
}
