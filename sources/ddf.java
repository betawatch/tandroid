// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class ddf {
    public static long a(v68 v68Var, int i, int i2) {
        v68Var.N(i);
        if (v68Var.a() < 5) {
            return -9223372036854775807L;
        }
        int m = v68Var.m();
        if ((8388608 & m) != 0 || ((2096896 & m) >> 8) != i2 || (m & 32) == 0 || v68Var.A() < 7 || v68Var.a() < 7 || (v68Var.A() & 16) != 16) {
            return -9223372036854775807L;
        }
        v68Var.k(0, 6, new byte[6]);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }
}
