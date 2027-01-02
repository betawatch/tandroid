// default package

import java.io.EOFException;
import java.io.InputStream;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rk5 {
    public static final v84 e = new v84((byte) 1);
    public final y39 a;
    public final uk5 b;
    public final sk5 c;
    public final kg4 d;

    public rk5(InputStream inputStream, long j, int i, uk5 uk5Var, sk5 sk5Var) {
        y39 y39Var = new y39(inputStream, j, i);
        this.a = y39Var;
        this.d = new kg4(y39Var);
        this.b = uk5Var;
        this.c = sk5Var;
    }

    public static String a(byte[] bArr, int i, ok5 ok5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (ok5Var != ok5.d || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = ok5Var.b;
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
            String str = new String(bArr, 0, i, ok5Var.a.name());
            return (str.length() <= 0 || str.charAt(0) != 65279) ? str : str.substring(1);
        } catch (Exception unused) {
            return "";
        }
    }

    public final ok5 b() {
        byte j0 = this.d.j0();
        if (j0 == 0) {
            return ok5.c;
        }
        if (j0 == 1) {
            return ok5.d;
        }
        if (j0 == 2) {
            return ok5.e;
        }
        if (j0 == 3) {
            return ok5.f;
        }
        throw new pk5(dja.j(j0, "Invalid encoding: "));
    }

    public final String c(int i, ok5 ok5Var) {
        if (i > this.a.f()) {
            throw new pk5(dja.j(i, "Could not read fixed-length string of length: "));
        }
        qk5 qk5Var = (qk5) e.get();
        byte[] bArr = qk5Var.a;
        if (i > bArr.length) {
            int length = bArr.length << 1;
            while (i > length) {
                length <<= 1;
            }
            bArr = new byte[length];
            qk5Var.a = bArr;
        }
        int i2 = 0;
        while (i2 < i) {
            int read = ((k61) this.d.a).read(bArr, i2, i - i2);
            if (read <= 0) {
                throw new EOFException();
            }
            i2 += read;
        }
        return a(bArr, i, ok5Var, true);
    }

    public final String d(int i, ok5 ok5Var) {
        int min = Math.min(i, (int) this.a.f());
        qk5 qk5Var = (qk5) e.get();
        byte[] bArr = qk5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            qk5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte j0 = this.d.j0();
            bArr[i3] = j0;
            if (j0 != 0 || (ok5Var == ok5.d && i2 == 0 && i3 % 2 != 0)) {
                i2 = 0;
            } else {
                i2++;
                byte b = ok5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, ok5Var, false);
                }
            }
        }
        throw new pk5("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        y39 y39Var = this.a;
        sb.append(y39Var.b);
        sb.append(", ");
        sb.append(y39Var.f());
        sb.append(" left]");
        return sb.toString();
    }
}
