// default package

import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class p8f {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static bc9 b(n28 n28Var, boolean z, boolean z2) {
        if (z) {
            c(3, n28Var, false);
        }
        n28Var.y((int) n28Var.r(), StandardCharsets.UTF_8);
        long r = n28Var.r();
        String[] strArr = new String[(int) r];
        for (int i = 0; i < r; i++) {
            strArr[i] = n28Var.y((int) n28Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (n28Var.A() & 1) == 0) {
            throw q28.a("framing bit expected to be set", null);
        }
        return new bc9(strArr, (byte) 20);
    }

    public static boolean c(int i, n28 n28Var, boolean z) {
        if (n28Var.a() < 7) {
            if (z) {
                return false;
            }
            throw q28.a("too short header: " + n28Var.a(), null);
        }
        if (n28Var.A() != i) {
            if (z) {
                return false;
            }
            throw q28.a("expected header type " + Integer.toHexString(i), null);
        }
        if (n28Var.A() == 118 && n28Var.A() == 111 && n28Var.A() == 114 && n28Var.A() == 98 && n28Var.A() == 105 && n28Var.A() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw q28.a("expected characters 'vorbis'", null);
    }
}
