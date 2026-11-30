// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class b6f {
    public static long a(i18 i18Var, int i, int i2) {
        i18Var.N(i);
        if (i18Var.a() < 5) {
            return -9223372036854775807L;
        }
        int m = i18Var.m();
        if ((8388608 & m) != 0 || ((2096896 & m) >> 8) != i2 || (m & 32) == 0 || i18Var.A() < 7 || i18Var.a() < 7 || (i18Var.A() & 16) != 16) {
            return -9223372036854775807L;
        }
        i18Var.k(0, 6, new byte[6]);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }
}
