// default package

import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class prf {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static dw8 b(ye8 ye8Var, boolean z, boolean z2) {
        if (z) {
            c(3, ye8Var, false);
        }
        ye8Var.y((int) ye8Var.r(), StandardCharsets.UTF_8);
        long r = ye8Var.r();
        String[] strArr = new String[(int) r];
        for (int i = 0; i < r; i++) {
            strArr[i] = ye8Var.y((int) ye8Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (ye8Var.A() & 1) == 0) {
            throw bf8.a("framing bit expected to be set", null);
        }
        return new dw8(strArr, (byte) 29);
    }

    public static boolean c(int i, ye8 ye8Var, boolean z) {
        if (ye8Var.a() < 7) {
            if (z) {
                return false;
            }
            throw bf8.a("too short header: " + ye8Var.a(), null);
        }
        if (ye8Var.A() != i) {
            if (z) {
                return false;
            }
            throw bf8.a("expected header type " + Integer.toHexString(i), null);
        }
        if (ye8Var.A() == 118 && ye8Var.A() == 111 && ye8Var.A() == 114 && ye8Var.A() == 98 && ye8Var.A() == 105 && ye8Var.A() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw bf8.a("expected characters 'vorbis'", null);
    }
}
