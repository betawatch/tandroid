// default package

import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class ifi {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static lxf b(r18 r18Var, boolean z, boolean z2) {
        if (z) {
            c(3, r18Var, false);
        }
        r18Var.y((int) r18Var.r(), StandardCharsets.UTF_8);
        long r = r18Var.r();
        String[] strArr = new String[(int) r];
        for (int i = 0; i < r; i++) {
            strArr[i] = r18Var.y((int) r18Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (r18Var.A() & 1) == 0) {
            throw u18.a("framing bit expected to be set", null);
        }
        return new lxf(strArr);
    }

    public static boolean c(int i, r18 r18Var, boolean z) {
        if (r18Var.a() < 7) {
            if (z) {
                return false;
            }
            throw u18.a("too short header: " + r18Var.a(), null);
        }
        if (r18Var.A() != i) {
            if (z) {
                return false;
            }
            throw u18.a("expected header type " + Integer.toHexString(i), null);
        }
        if (r18Var.A() == 118 && r18Var.A() == 111 && r18Var.A() == 114 && r18Var.A() == 98 && r18Var.A() == 105 && r18Var.A() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw u18.a("expected characters 'vorbis'", null);
    }
}
