// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class p3f {
    public static long a(b08 b08Var, int i, int i2) {
        b08Var.N(i);
        if (b08Var.a() < 5) {
            return -9223372036854775807L;
        }
        int m = b08Var.m();
        if ((8388608 & m) != 0 || ((2096896 & m) >> 8) != i2 || (m & 32) == 0 || b08Var.A() < 7 || b08Var.a() < 7 || (b08Var.A() & 16) != 16) {
            return -9223372036854775807L;
        }
        b08Var.k(0, 6, new byte[6]);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }
}
