// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class ggf {
    public static long a(m88 m88Var, int i, int i2) {
        m88Var.N(i);
        if (m88Var.a() < 5) {
            return -9223372036854775807L;
        }
        int m = m88Var.m();
        if ((8388608 & m) != 0 || ((2096896 & m) >> 8) != i2 || (m & 32) == 0 || m88Var.A() < 7 || m88Var.a() < 7 || (m88Var.A() & 16) != 16) {
            return -9223372036854775807L;
        }
        m88Var.k(0, 6, new byte[6]);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }
}
