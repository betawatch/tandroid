// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class g7f {
    public static long a(m28 m28Var, int i, int i2) {
        m28Var.N(i);
        if (m28Var.a() < 5) {
            return -9223372036854775807L;
        }
        int m = m28Var.m();
        if ((8388608 & m) != 0 || ((2096896 & m) >> 8) != i2 || (m & 32) == 0 || m28Var.A() < 7 || m28Var.a() < 7 || (m28Var.A() & 16) != 16) {
            return -9223372036854775807L;
        }
        m28Var.k(0, 6, new byte[6]);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }
}
