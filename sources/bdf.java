// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class bdf {
    public static long a(t68 t68Var, int i, int i2) {
        t68Var.N(i);
        if (t68Var.a() < 5) {
            return -9223372036854775807L;
        }
        int m = t68Var.m();
        if ((8388608 & m) != 0 || ((2096896 & m) >> 8) != i2 || (m & 32) == 0 || t68Var.A() < 7 || t68Var.a() < 7 || (t68Var.A() & 16) != 16) {
            return -9223372036854775807L;
        }
        t68Var.k(0, 6, new byte[6]);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }
}
