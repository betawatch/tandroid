// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class f8f {
    public static long a(d38 d38Var, int i, int i2) {
        d38Var.N(i);
        if (d38Var.a() < 5) {
            return -9223372036854775807L;
        }
        int m = d38Var.m();
        if ((8388608 & m) != 0 || ((2096896 & m) >> 8) != i2 || (m & 32) == 0 || d38Var.A() < 7 || d38Var.a() < 7 || (d38Var.A() & 16) != 16) {
            return -9223372036854775807L;
        }
        d38Var.k(0, 6, new byte[6]);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }
}
