// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class fpf {
    public static long a(yd8 yd8Var, int i, int i2) {
        yd8Var.N(i);
        if (yd8Var.a() < 5) {
            return -9223372036854775807L;
        }
        int m = yd8Var.m();
        if ((8388608 & m) != 0 || ((2096896 & m) >> 8) != i2 || (m & 32) == 0 || yd8Var.A() < 7 || yd8Var.a() < 7 || (yd8Var.A() & 16) != 16) {
            return -9223372036854775807L;
        }
        yd8Var.k(0, 6, new byte[6]);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }
}
