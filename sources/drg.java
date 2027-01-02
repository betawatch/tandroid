// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class drg {
    public static final byte[] a = {0, 0, 0, 0, 16, 0, Byte.MIN_VALUE, 0, 0, -86, 0, 56, -101, 113};
    public static final byte[] b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    public static boolean a(ab3 ab3Var) {
        r18 r18Var = new r18(8);
        int i = j5g.a(ab3Var, r18Var).a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        ab3Var.j(r18Var.a, 0, 4, false);
        r18Var.N(0);
        int m = r18Var.m();
        if (m == 1463899717) {
            return true;
        }
        dog.d("WavHeaderReader", "Unsupported form type: " + m);
        return false;
    }

    public static j5g b(int i, ab3 ab3Var, r18 r18Var) {
        j5g a2 = j5g.a(ab3Var, r18Var);
        while (true) {
            int i2 = a2.a;
            if (i2 == i) {
                return a2;
            }
            qm8.q(i2, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
            long j = a2.b;
            long j2 = 8 + j;
            if (j % 2 != 0) {
                j2 = 9 + j;
            }
            if (j2 > 2147483647L) {
                throw u18.d("Chunk is too large (~2GB+) to skip; id: " + i2);
            }
            ab3Var.h((int) j2, false);
            a2 = j5g.a(ab3Var, r18Var);
        }
    }
}
