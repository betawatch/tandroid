// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class cbf {
    public static long a(z58 z58Var, int i, int i2) {
        z58Var.N(i);
        if (z58Var.a() < 5) {
            return -9223372036854775807L;
        }
        int m = z58Var.m();
        if ((8388608 & m) != 0 || ((2096896 & m) >> 8) != i2 || (m & 32) == 0 || z58Var.A() < 7 || z58Var.a() < 7 || (z58Var.A() & 16) != 16) {
            return -9223372036854775807L;
        }
        z58Var.k(0, 6, new byte[6]);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }
}
