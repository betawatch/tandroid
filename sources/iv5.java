// default package

import java.io.EOFException;
import java.io.InputStream;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class iv5 {
    public static final dg4 e = new dg4((byte) 1);
    public final ck9 a;
    public final lv5 b;
    public final jv5 c;
    public final hk3 d;

    public iv5(InputStream inputStream, long j, int i, lv5 lv5Var, jv5 jv5Var) {
        ck9 ck9Var = new ck9(inputStream, j, i);
        this.a = ck9Var;
        this.d = new hk3(ck9Var, (byte) 15);
        this.b = lv5Var;
        this.c = jv5Var;
    }

    public static String a(byte[] bArr, int i, fv5 fv5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (fv5Var != fv5.d || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = fv5Var.b;
                    if (i2 == b) {
                        i = (i3 + 1) - b;
                        break;
                    }
                } else {
                    i2 = 0;
                }
            }
        }
        try {
            String str = new String(bArr, 0, i, fv5Var.a.name());
            return (str.length() <= 0 || str.charAt(0) != 65279) ? str : str.substring(1);
        } catch (Exception unused) {
            return "";
        }
    }

    public final fv5 b() {
        byte R = this.d.R();
        if (R == 0) {
            return fv5.c;
        }
        if (R == 1) {
            return fv5.d;
        }
        if (R == 2) {
            return fv5.e;
        }
        if (R == 3) {
            return fv5.f;
        }
        throw new gv5(ayb.i(R, "Invalid encoding: "));
    }

    public final String c(int i, fv5 fv5Var) {
        if (i > this.a.f()) {
            throw new gv5(ayb.i(i, "Could not read fixed-length string of length: "));
        }
        hv5 hv5Var = (hv5) e.get();
        byte[] bArr = hv5Var.a;
        if (i > bArr.length) {
            int length = bArr.length << 1;
            while (i > length) {
                length <<= 1;
            }
            bArr = new byte[length];
            hv5Var.a = bArr;
        }
        int i2 = 0;
        while (i2 < i) {
            int read = ((f81) this.d.b).read(bArr, i2, i - i2);
            if (read <= 0) {
                throw new EOFException();
            }
            i2 += read;
        }
        return a(bArr, i, fv5Var, true);
    }

    public final String d(int i, fv5 fv5Var) {
        int min = Math.min(i, (int) this.a.f());
        hv5 hv5Var = (hv5) e.get();
        byte[] bArr = hv5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            hv5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte R = this.d.R();
            bArr[i3] = R;
            if (R != 0 || (fv5Var == fv5.d && i2 == 0 && i3 % 2 != 0)) {
                i2 = 0;
            } else {
                i2++;
                byte b = fv5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, fv5Var, false);
                }
            }
        }
        throw new gv5("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        ck9 ck9Var = this.a;
        sb.append(ck9Var.b);
        sb.append(", ");
        sb.append(ck9Var.f());
        sb.append(" left]");
        return sb.toString();
    }
}
