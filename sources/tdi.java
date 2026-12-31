// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class tdi {
    public static long a(h48 h48Var, int i, int i2) {
        h48Var.N(i);
        if (h48Var.a() < 5) {
            return -9223372036854775807L;
        }
        int m = h48Var.m();
        if ((8388608 & m) != 0 || ((2096896 & m) >> 8) != i2 || (m & 32) == 0 || h48Var.A() < 7 || h48Var.a() < 7 || (h48Var.A() & 16) != 16) {
            return -9223372036854775807L;
        }
        h48Var.k(0, 6, new byte[6]);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }
}
