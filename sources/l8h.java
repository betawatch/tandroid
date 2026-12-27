// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class l8h {
    public static long a(td8 td8Var, int i, int i2) {
        td8Var.N(i);
        if (td8Var.a() < 5) {
            return -9223372036854775807L;
        }
        int m = td8Var.m();
        if ((8388608 & m) != 0 || ((2096896 & m) >> 8) != i2 || (m & 32) == 0 || td8Var.A() < 7 || td8Var.a() < 7 || (td8Var.A() & 16) != 16) {
            return -9223372036854775807L;
        }
        td8Var.k(0, 6, new byte[6]);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }
}
