// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class g8f {
    public static long a(d38 d38Var, int i, int i2) {
        d38Var.N(i);
        if (d38Var.a() < 5) {
            return -9223372036854775807L;
        }
        int m = d38Var.m();
        if ((8388608 & m) != 0 || ((2096896 & m) >> 8) != i2 || (m & 32) == 0 || d38Var.A() < 7 || d38Var.a() < 7 || (d38Var.A() & 16) != 16) {
            return -9223372036854775807L;
        }
        d38Var.k(0, 6, new byte[6]);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }
}
