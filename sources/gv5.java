// default package

import java.io.EOFException;
import java.io.InputStream;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gv5 {
    public static final cg4 e = new cg4((byte) 1);
    public final cj9 a;
    public final jv5 b;
    public final hv5 c;
    public final gk3 d;

    public gv5(InputStream inputStream, long j, int i, jv5 jv5Var, hv5 hv5Var) {
        cj9 cj9Var = new cj9(inputStream, j, i);
        this.a = cj9Var;
        this.d = new gk3(cj9Var, (byte) 15);
        this.b = jv5Var;
        this.c = hv5Var;
    }

    public static String a(byte[] bArr, int i, dv5 dv5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (dv5Var != dv5.d || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = dv5Var.b;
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
            String str = new String(bArr, 0, i, dv5Var.a.name());
            return (str.length() <= 0 || str.charAt(0) != 65279) ? str : str.substring(1);
        } catch (Exception unused) {
            return "";
        }
    }

    public final dv5 b() {
        byte R = this.d.R();
        if (R == 0) {
            return dv5.c;
        }
        if (R == 1) {
            return dv5.d;
        }
        if (R == 2) {
            return dv5.e;
        }
        if (R == 3) {
            return dv5.f;
        }
        throw new ev5(uwb.i(R, "Invalid encoding: "));
    }

    public final String c(int i, dv5 dv5Var) {
        if (i > this.a.f()) {
            throw new ev5(uwb.i(i, "Could not read fixed-length string of length: "));
        }
        fv5 fv5Var = (fv5) e.get();
        byte[] bArr = fv5Var.a;
        if (i > bArr.length) {
            int length = bArr.length << 1;
            while (i > length) {
                length <<= 1;
            }
            bArr = new byte[length];
            fv5Var.a = bArr;
        }
        int i2 = 0;
        while (i2 < i) {
            int read = ((e81) this.d.b).read(bArr, i2, i - i2);
            if (read <= 0) {
                throw new EOFException();
            }
            i2 += read;
        }
        return a(bArr, i, dv5Var, true);
    }

    public final String d(int i, dv5 dv5Var) {
        int min = Math.min(i, (int) this.a.f());
        fv5 fv5Var = (fv5) e.get();
        byte[] bArr = fv5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            fv5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte R = this.d.R();
            bArr[i3] = R;
            if (R != 0 || (dv5Var == dv5.d && i2 == 0 && i3 % 2 != 0)) {
                i2 = 0;
            } else {
                i2++;
                byte b = dv5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, dv5Var, false);
                }
            }
        }
        throw new ev5("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        cj9 cj9Var = this.a;
        sb.append(cj9Var.b);
        sb.append(", ");
        sb.append(cj9Var.f());
        sb.append(" left]");
        return sb.toString();
    }
}
