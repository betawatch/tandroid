// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class aaf {
    public static long a(l48 l48Var, int i, int i2) {
        l48Var.N(i);
        if (l48Var.a() < 5) {
            return -9223372036854775807L;
        }
        int m = l48Var.m();
        if ((8388608 & m) != 0 || ((2096896 & m) >> 8) != i2 || (m & 32) == 0 || l48Var.A() < 7 || l48Var.a() < 7 || (l48Var.A() & 16) != 16) {
            return -9223372036854775807L;
        }
        l48Var.k(0, 6, new byte[6]);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }
}
