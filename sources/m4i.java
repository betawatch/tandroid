// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class m4i {
    public static long a(r88 r88Var, int i, int i2) {
        r88Var.N(i);
        if (r88Var.a() < 5) {
            return -9223372036854775807L;
        }
        int m = r88Var.m();
        if ((8388608 & m) != 0 || ((2096896 & m) >> 8) != i2 || (m & 32) == 0 || r88Var.A() < 7 || r88Var.a() < 7 || (r88Var.A() & 16) != 16) {
            return -9223372036854775807L;
        }
        r88Var.k(0, 6, new byte[6]);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }
}
