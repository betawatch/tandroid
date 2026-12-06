// default package

import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class nbf {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static n59 b(r48 r48Var, boolean z, boolean z2) {
        if (z) {
            c(3, r48Var, false);
        }
        r48Var.y((int) r48Var.r(), StandardCharsets.UTF_8);
        long r = r48Var.r();
        String[] strArr = new String[(int) r];
        for (int i = 0; i < r; i++) {
            strArr[i] = r48Var.y((int) r48Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (r48Var.A() & 1) == 0) {
            throw u48.a("framing bit expected to be set", null);
        }
        return new n59(strArr, (byte) 23);
    }

    public static boolean c(int i, r48 r48Var, boolean z) {
        if (r48Var.a() < 7) {
            if (z) {
                return false;
            }
            throw u48.a("too short header: " + r48Var.a(), null);
        }
        if (r48Var.A() != i) {
            if (z) {
                return false;
            }
            throw u48.a("expected header type " + Integer.toHexString(i), null);
        }
        if (r48Var.A() == 118 && r48Var.A() == 111 && r48Var.A() == 114 && r48Var.A() == 98 && r48Var.A() == 105 && r48Var.A() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw u48.a("expected characters 'vorbis'", null);
    }
}
