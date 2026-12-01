// default package

import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class o8f {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static ac9 b(m28 m28Var, boolean z, boolean z2) {
        if (z) {
            c(3, m28Var, false);
        }
        m28Var.y((int) m28Var.r(), StandardCharsets.UTF_8);
        long r = m28Var.r();
        String[] strArr = new String[(int) r];
        for (int i = 0; i < r; i++) {
            strArr[i] = m28Var.y((int) m28Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (m28Var.A() & 1) == 0) {
            throw p28.a("framing bit expected to be set", null);
        }
        return new ac9(strArr, (byte) 20);
    }

    public static boolean c(int i, m28 m28Var, boolean z) {
        if (m28Var.a() < 7) {
            if (z) {
                return false;
            }
            throw p28.a("too short header: " + m28Var.a(), null);
        }
        if (m28Var.A() != i) {
            if (z) {
                return false;
            }
            throw p28.a("expected header type " + Integer.toHexString(i), null);
        }
        if (m28Var.A() == 118 && m28Var.A() == 111 && m28Var.A() == 114 && m28Var.A() == 98 && m28Var.A() == 105 && m28Var.A() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw p28.a("expected characters 'vorbis'", null);
    }
}
