// default package

import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class r9h {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static h8a b(td8 td8Var, boolean z, boolean z2) {
        if (z) {
            c(3, td8Var, false);
        }
        td8Var.y((int) td8Var.r(), StandardCharsets.UTF_8);
        long r = td8Var.r();
        String[] strArr = new String[(int) r];
        for (int i = 0; i < r; i++) {
            strArr[i] = td8Var.y((int) td8Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (td8Var.A() & 1) == 0) {
            throw wd8.a("framing bit expected to be set", null);
        }
        return new h8a(strArr, (byte) 15);
    }

    public static boolean c(int i, td8 td8Var, boolean z) {
        if (td8Var.a() < 7) {
            if (z) {
                return false;
            }
            throw wd8.a("too short header: " + td8Var.a(), null);
        }
        if (td8Var.A() != i) {
            if (z) {
                return false;
            }
            throw wd8.a("expected header type " + Integer.toHexString(i), null);
        }
        if (td8Var.A() == 118 && td8Var.A() == 111 && td8Var.A() == 114 && td8Var.A() == 98 && td8Var.A() == 105 && td8Var.A() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw wd8.a("expected characters 'vorbis'", null);
    }
}
