// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class uaf {
    public static long a(o58 o58Var, int i, int i2) {
        o58Var.N(i);
        if (o58Var.a() < 5) {
            return -9223372036854775807L;
        }
        int m = o58Var.m();
        if ((8388608 & m) != 0 || ((2096896 & m) >> 8) != i2 || (m & 32) == 0 || o58Var.A() < 7 || o58Var.a() < 7 || (o58Var.A() & 16) != 16) {
            return -9223372036854775807L;
        }
        o58Var.k(0, 6, new byte[6]);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }
}
