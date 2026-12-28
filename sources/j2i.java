// default package

import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class j2i {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static qlf b(z68 z68Var, boolean z, boolean z2) {
        if (z) {
            c(3, z68Var, false);
        }
        z68Var.y((int) z68Var.r(), StandardCharsets.UTF_8);
        long r = z68Var.r();
        String[] strArr = new String[(int) r];
        for (int i = 0; i < r; i++) {
            strArr[i] = z68Var.y((int) z68Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (z68Var.A() & 1) == 0) {
            throw c78.a("framing bit expected to be set", null);
        }
        return new qlf(strArr);
    }

    public static boolean c(int i, z68 z68Var, boolean z) {
        if (z68Var.a() < 7) {
            if (z) {
                return false;
            }
            throw c78.a("too short header: " + z68Var.a(), null);
        }
        if (z68Var.A() != i) {
            if (z) {
                return false;
            }
            throw c78.a("expected header type " + Integer.toHexString(i), null);
        }
        if (z68Var.A() == 118 && z68Var.A() == 111 && z68Var.A() == 114 && z68Var.A() == 98 && z68Var.A() == 105 && z68Var.A() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw c78.a("expected characters 'vorbis'", null);
    }
}
