// default package

import java.io.EOFException;
import java.io.InputStream;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class al5 {
    public static final y94 e = new y94((byte) 1);
    public final b59 a;
    public final dl5 b;
    public final bl5 c;
    public final tk3 d;

    public al5(InputStream inputStream, long j, int i, dl5 dl5Var, bl5 bl5Var) {
        b59 b59Var = new b59(inputStream, j, i);
        this.a = b59Var;
        this.d = new tk3(b59Var, (byte) 11);
        this.b = dl5Var;
        this.c = bl5Var;
    }

    public static String a(byte[] bArr, int i, xk5 xk5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (xk5Var != xk5.d || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = xk5Var.b;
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
            String str = new String(bArr, 0, i, xk5Var.a.name());
            return (str.length() <= 0 || str.charAt(0) != 65279) ? str : str.substring(1);
        } catch (Exception unused) {
            return "";
        }
    }

    public final xk5 b() {
        byte H = this.d.H();
        if (H == 0) {
            return xk5.c;
        }
        if (H == 1) {
            return xk5.d;
        }
        if (H == 2) {
            return xk5.e;
        }
        if (H == 3) {
            return xk5.f;
        }
        throw new yk5(mk9.k(H, "Invalid encoding: "));
    }

    public final String c(int i, xk5 xk5Var) {
        if (i > this.a.e()) {
            throw new yk5(mk9.k(i, "Could not read fixed-length string of length: "));
        }
        zk5 zk5Var = (zk5) e.get();
        byte[] bArr = zk5Var.a;
        if (i > bArr.length) {
            int length = bArr.length << 1;
            while (i > length) {
                length <<= 1;
            }
            bArr = new byte[length];
            zk5Var.a = bArr;
        }
        int i2 = 0;
        while (i2 < i) {
            int read = ((i61) this.d.b).read(bArr, i2, i - i2);
            if (read <= 0) {
                throw new EOFException();
            }
            i2 += read;
        }
        return a(bArr, i, xk5Var, true);
    }

    public final String d(int i, xk5 xk5Var) {
        int min = Math.min(i, (int) this.a.e());
        zk5 zk5Var = (zk5) e.get();
        byte[] bArr = zk5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            zk5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte H = this.d.H();
            bArr[i3] = H;
            if (H != 0 || (xk5Var == xk5.d && i2 == 0 && i3 % 2 != 0)) {
                i2 = 0;
            } else {
                i2++;
                byte b = xk5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, xk5Var, false);
                }
            }
        }
        throw new yk5("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        b59 b59Var = this.a;
        sb.append(b59Var.b);
        sb.append(", ");
        sb.append(b59Var.e());
        sb.append(" left]");
        return sb.toString();
    }
}
