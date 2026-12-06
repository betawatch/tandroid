// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class faf {
    public static long a(r48 r48Var, int i, int i2) {
        r48Var.N(i);
        if (r48Var.a() < 5) {
            return -9223372036854775807L;
        }
        int m = r48Var.m();
        if ((8388608 & m) != 0 || ((2096896 & m) >> 8) != i2 || (m & 32) == 0 || r48Var.A() < 7 || r48Var.a() < 7 || (r48Var.A() & 16) != 16) {
            return -9223372036854775807L;
        }
        r48Var.k(0, 6, new byte[6]);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }
}
