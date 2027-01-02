// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class oei {
    public static long a(r18 r18Var, int i, int i2) {
        r18Var.N(i);
        if (r18Var.a() < 5) {
            return -9223372036854775807L;
        }
        int m = r18Var.m();
        if ((8388608 & m) != 0 || ((2096896 & m) >> 8) != i2 || (m & 32) == 0 || r18Var.A() < 7 || r18Var.a() < 7 || (r18Var.A() & 16) != 16) {
            return -9223372036854775807L;
        }
        r18Var.k(0, 6, new byte[6]);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }
}
