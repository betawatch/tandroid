// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class h7f {
    public static long a(n28 n28Var, int i, int i2) {
        n28Var.N(i);
        if (n28Var.a() < 5) {
            return -9223372036854775807L;
        }
        int m = n28Var.m();
        if ((8388608 & m) != 0 || ((2096896 & m) >> 8) != i2 || (m & 32) == 0 || n28Var.A() < 7 || n28Var.a() < 7 || (n28Var.A() & 16) != 16) {
            return -9223372036854775807L;
        }
        n28Var.k(0, 6, new byte[6]);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }
}
