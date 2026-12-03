// default package

import java.io.EOFException;
import java.io.InputStream;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class an5 {
    public static final va4 e = new va4((byte) 1);
    public final v79 a;
    public final dn5 b;
    public final bn5 c;
    public final fj4 d;

    public an5(InputStream inputStream, long j, int i, dn5 dn5Var, bn5 bn5Var) {
        v79 v79Var = new v79(inputStream, j, i);
        this.a = v79Var;
        this.d = new fj4(v79Var, (byte) 8);
        this.b = dn5Var;
        this.c = bn5Var;
    }

    public static String a(byte[] bArr, int i, xm5 xm5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (xm5Var != xm5.d || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = xm5Var.b;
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
            String str = new String(bArr, 0, i, xm5Var.a.name());
            return (str.length() <= 0 || str.charAt(0) != 65279) ? str : str.substring(1);
        } catch (Exception unused) {
            return "";
        }
    }

    public final xm5 b() {
        byte a0 = this.d.a0();
        if (a0 == 0) {
            return xm5.c;
        }
        if (a0 == 1) {
            return xm5.d;
        }
        if (a0 == 2) {
            return xm5.e;
        }
        if (a0 == 3) {
            return xm5.f;
        }
        throw new ym5(cn9.k(a0, "Invalid encoding: "));
    }

    public final String c(int i, xm5 xm5Var) {
        if (i > this.a.e()) {
            throw new ym5(cn9.k(i, "Could not read fixed-length string of length: "));
        }
        zm5 zm5Var = (zm5) e.get();
        byte[] bArr = zm5Var.a;
        if (i > bArr.length) {
            int length = bArr.length << 1;
            while (i > length) {
                length <<= 1;
            }
            bArr = new byte[length];
            zm5Var.a = bArr;
        }
        int i2 = 0;
        while (i2 < i) {
            int read = ((g61) this.d.b).read(bArr, i2, i - i2);
            if (read <= 0) {
                throw new EOFException();
            }
            i2 += read;
        }
        return a(bArr, i, xm5Var, true);
    }

    public final String d(int i, xm5 xm5Var) {
        int min = Math.min(i, (int) this.a.e());
        zm5 zm5Var = (zm5) e.get();
        byte[] bArr = zm5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            zm5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte a0 = this.d.a0();
            bArr[i3] = a0;
            if (a0 != 0 || (xm5Var == xm5.d && i2 == 0 && i3 % 2 != 0)) {
                i2 = 0;
            } else {
                i2++;
                byte b = xm5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, xm5Var, false);
                }
            }
        }
        throw new ym5("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        v79 v79Var = this.a;
        sb.append(v79Var.b);
        sb.append(", ");
        sb.append(v79Var.e());
        sb.append(" left]");
        return sb.toString();
    }
}
