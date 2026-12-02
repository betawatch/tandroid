// default package

import java.io.EOFException;
import java.io.InputStream;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class gm5 {
    public static final ba4 e = new ba4((byte) 1);
    public final e79 a;
    public final jm5 b;
    public final hm5 c;
    public final li4 d;

    public gm5(InputStream inputStream, long j, int i, jm5 jm5Var, hm5 hm5Var) {
        e79 e79Var = new e79(inputStream, j, i);
        this.a = e79Var;
        this.d = new li4(e79Var, (byte) 8);
        this.b = jm5Var;
        this.c = hm5Var;
    }

    public static String a(byte[] bArr, int i, dm5 dm5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (dm5Var != dm5.d || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = dm5Var.b;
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
            String str = new String(bArr, 0, i, dm5Var.a.name());
            return (str.length() <= 0 || str.charAt(0) != 65279) ? str : str.substring(1);
        } catch (Exception unused) {
            return "";
        }
    }

    public final dm5 b() {
        byte P = this.d.P();
        if (P == 0) {
            return dm5.c;
        }
        if (P == 1) {
            return dm5.d;
        }
        if (P == 2) {
            return dm5.e;
        }
        if (P == 3) {
            return dm5.f;
        }
        throw new em5(nm9.j(P, "Invalid encoding: "));
    }

    public final String c(int i, dm5 dm5Var) {
        if (i > this.a.e()) {
            throw new em5(nm9.j(i, "Could not read fixed-length string of length: "));
        }
        fm5 fm5Var = (fm5) e.get();
        byte[] bArr = fm5Var.a;
        if (i > bArr.length) {
            int length = bArr.length << 1;
            while (i > length) {
                length <<= 1;
            }
            bArr = new byte[length];
            fm5Var.a = bArr;
        }
        int i2 = 0;
        while (i2 < i) {
            int read = ((u51) this.d.b).read(bArr, i2, i - i2);
            if (read <= 0) {
                throw new EOFException();
            }
            i2 += read;
        }
        return a(bArr, i, dm5Var, true);
    }

    public final String d(int i, dm5 dm5Var) {
        int min = Math.min(i, (int) this.a.e());
        fm5 fm5Var = (fm5) e.get();
        byte[] bArr = fm5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            fm5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte P = this.d.P();
            bArr[i3] = P;
            if (P != 0 || (dm5Var == dm5.d && i2 == 0 && i3 % 2 != 0)) {
                i2 = 0;
            } else {
                i2++;
                byte b = dm5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, dm5Var, false);
                }
            }
        }
        throw new em5("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        e79 e79Var = this.a;
        sb.append(e79Var.b);
        sb.append(", ");
        sb.append(e79Var.e());
        sb.append(" left]");
        return sb.toString();
    }
}
