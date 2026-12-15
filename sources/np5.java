// default package

import java.io.EOFException;
import java.io.InputStream;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class np5 {
    public static final qb4 e = new qb4((byte) 1);
    public final lb9 a;
    public final qp5 b;
    public final op5 c;
    public final vl4 d;

    public np5(InputStream inputStream, long j, int i, qp5 qp5Var, op5 op5Var) {
        lb9 lb9Var = new lb9(inputStream, j, i);
        this.a = lb9Var;
        this.d = new vl4(lb9Var, (byte) 9);
        this.b = qp5Var;
        this.c = op5Var;
    }

    public static String a(byte[] bArr, int i, kp5 kp5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (kp5Var != kp5.d || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = kp5Var.b;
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
            String str = new String(bArr, 0, i, kp5Var.a.name());
            return (str.length() <= 0 || str.charAt(0) != 65279) ? str : str.substring(1);
        } catch (Exception unused) {
            return "";
        }
    }

    public final kp5 b() {
        byte G = this.d.G();
        if (G == 0) {
            return kp5.c;
        }
        if (G == 1) {
            return kp5.d;
        }
        if (G == 2) {
            return kp5.e;
        }
        if (G == 3) {
            return kp5.f;
        }
        throw new lp5(ms9.j(G, "Invalid encoding: "));
    }

    public final String c(int i, kp5 kp5Var) {
        if (i > this.a.e()) {
            throw new lp5(ms9.j(i, "Could not read fixed-length string of length: "));
        }
        mp5 mp5Var = (mp5) e.get();
        byte[] bArr = mp5Var.a;
        if (i > bArr.length) {
            int length = bArr.length << 1;
            while (i > length) {
                length <<= 1;
            }
            bArr = new byte[length];
            mp5Var.a = bArr;
        }
        int i2 = 0;
        while (i2 < i) {
            int read = ((u61) this.d.b).read(bArr, i2, i - i2);
            if (read <= 0) {
                throw new EOFException();
            }
            i2 += read;
        }
        return a(bArr, i, kp5Var, true);
    }

    public final String d(int i, kp5 kp5Var) {
        int min = Math.min(i, (int) this.a.e());
        mp5 mp5Var = (mp5) e.get();
        byte[] bArr = mp5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            mp5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte G = this.d.G();
            bArr[i3] = G;
            if (G != 0 || (kp5Var == kp5.d && i2 == 0 && i3 % 2 != 0)) {
                i2 = 0;
            } else {
                i2++;
                byte b = kp5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, kp5Var, false);
                }
            }
        }
        throw new lp5("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        lb9 lb9Var = this.a;
        sb.append(lb9Var.b);
        sb.append(", ");
        sb.append(lb9Var.e());
        sb.append(" left]");
        return sb.toString();
    }
}
