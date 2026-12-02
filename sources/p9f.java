// default package

import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class p9f {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static gw8 b(d38 d38Var, boolean z, boolean z2) {
        if (z) {
            c(3, d38Var, false);
        }
        d38Var.y((int) d38Var.r(), StandardCharsets.UTF_8);
        long r = d38Var.r();
        String[] strArr = new String[(int) r];
        for (int i = 0; i < r; i++) {
            strArr[i] = d38Var.y((int) d38Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (d38Var.A() & 1) == 0) {
            throw g38.a("framing bit expected to be set", null);
        }
        return new gw8(strArr, (byte) 22);
    }

    public static boolean c(int i, d38 d38Var, boolean z) {
        if (d38Var.a() < 7) {
            if (z) {
                return false;
            }
            throw g38.a("too short header: " + d38Var.a(), null);
        }
        if (d38Var.A() != i) {
            if (z) {
                return false;
            }
            throw g38.a("expected header type " + Integer.toHexString(i), null);
        }
        if (d38Var.A() == 118 && d38Var.A() == 111 && d38Var.A() == 114 && d38Var.A() == 98 && d38Var.A() == 105 && d38Var.A() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw g38.a("expected characters 'vorbis'", null);
    }
}
