// default package

import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class def {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static r89 b(s68 s68Var, boolean z, boolean z2) {
        if (z) {
            c(3, s68Var, false);
        }
        s68Var.y((int) s68Var.r(), StandardCharsets.UTF_8);
        long r = s68Var.r();
        String[] strArr = new String[(int) r];
        for (int i = 0; i < r; i++) {
            strArr[i] = s68Var.y((int) s68Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (s68Var.A() & 1) == 0) {
            throw v68.a("framing bit expected to be set", null);
        }
        return new r89(strArr, (byte) 20);
    }

    public static boolean c(int i, s68 s68Var, boolean z) {
        if (s68Var.a() < 7) {
            if (z) {
                return false;
            }
            throw v68.a("too short header: " + s68Var.a(), null);
        }
        if (s68Var.A() != i) {
            if (z) {
                return false;
            }
            throw v68.a("expected header type " + Integer.toHexString(i), null);
        }
        if (s68Var.A() == 118 && s68Var.A() == 111 && s68Var.A() == 114 && s68Var.A() == 98 && s68Var.A() == 105 && s68Var.A() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw v68.a("expected characters 'vorbis'", null);
    }
}
