// default package

import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class hbf {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static e59 b(l48 l48Var, boolean z, boolean z2) {
        if (z) {
            c(3, l48Var, false);
        }
        l48Var.y((int) l48Var.r(), StandardCharsets.UTF_8);
        long r = l48Var.r();
        String[] strArr = new String[(int) r];
        for (int i = 0; i < r; i++) {
            strArr[i] = l48Var.y((int) l48Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (l48Var.A() & 1) == 0) {
            throw o48.a("framing bit expected to be set", null);
        }
        return new e59(strArr, (byte) 22);
    }

    public static boolean c(int i, l48 l48Var, boolean z) {
        if (l48Var.a() < 7) {
            if (z) {
                return false;
            }
            throw o48.a("too short header: " + l48Var.a(), null);
        }
        if (l48Var.A() != i) {
            if (z) {
                return false;
            }
            throw o48.a("expected header type " + Integer.toHexString(i), null);
        }
        if (l48Var.A() == 118 && l48Var.A() == 111 && l48Var.A() == 114 && l48Var.A() == 98 && l48Var.A() == 105 && l48Var.A() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw o48.a("expected characters 'vorbis'", null);
    }
}
