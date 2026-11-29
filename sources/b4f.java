// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class b4f {
    public static long a(n08 n08Var, int i, int i2) {
        n08Var.N(i);
        if (n08Var.a() < 5) {
            return -9223372036854775807L;
        }
        int m = n08Var.m();
        if ((8388608 & m) != 0 || ((2096896 & m) >> 8) != i2 || (m & 32) == 0 || n08Var.A() < 7 || n08Var.a() < 7 || (n08Var.A() & 16) != 16) {
            return -9223372036854775807L;
        }
        n08Var.k(0, 6, new byte[6]);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }
}
