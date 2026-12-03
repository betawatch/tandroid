// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class f8f {
    public static long a(c38 c38Var, int i, int i2) {
        c38Var.N(i);
        if (c38Var.a() < 5) {
            return -9223372036854775807L;
        }
        int m = c38Var.m();
        if ((8388608 & m) != 0 || ((2096896 & m) >> 8) != i2 || (m & 32) == 0 || c38Var.A() < 7 || c38Var.a() < 7 || (c38Var.A() & 16) != 16) {
            return -9223372036854775807L;
        }
        c38Var.k(0, 6, new byte[6]);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }
}
