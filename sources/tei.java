// default package

import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class tei {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static nxf b(h48 h48Var, boolean z, boolean z2) {
        if (z) {
            c(3, h48Var, false);
        }
        h48Var.y((int) h48Var.r(), StandardCharsets.UTF_8);
        long r = h48Var.r();
        String[] strArr = new String[(int) r];
        for (int i = 0; i < r; i++) {
            strArr[i] = h48Var.y((int) h48Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (h48Var.A() & 1) == 0) {
            throw k48.a("framing bit expected to be set", null);
        }
        return new nxf(strArr);
    }

    public static boolean c(int i, h48 h48Var, boolean z) {
        if (h48Var.a() < 7) {
            if (z) {
                return false;
            }
            throw k48.a("too short header: " + h48Var.a(), null);
        }
        if (h48Var.A() != i) {
            if (z) {
                return false;
            }
            throw k48.a("expected header type " + Integer.toHexString(i), null);
        }
        if (h48Var.A() == 118 && h48Var.A() == 111 && h48Var.A() == 114 && h48Var.A() == 98 && h48Var.A() == 105 && h48Var.A() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw k48.a("expected characters 'vorbis'", null);
    }
}
