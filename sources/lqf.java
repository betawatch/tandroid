// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class lqf {
    public static long a(ye8 ye8Var, int i, int i2) {
        ye8Var.N(i);
        if (ye8Var.a() < 5) {
            return -9223372036854775807L;
        }
        int m = ye8Var.m();
        if ((8388608 & m) != 0 || ((2096896 & m) >> 8) != i2 || (m & 32) == 0 || ye8Var.A() < 7 || ye8Var.a() < 7 || (ye8Var.A() & 16) != 16) {
            return -9223372036854775807L;
        }
        ye8Var.k(0, 6, new byte[6]);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }
}
