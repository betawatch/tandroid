// default package

import java.io.EOFException;
import java.io.InputStream;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class pn5 {
    public static final za4 e = new za4((byte) 1);
    public final o99 a;
    public final sn5 b;
    public final qn5 c;
    public final xu4 d;

    public pn5(InputStream inputStream, long j, int i, sn5 sn5Var, qn5 qn5Var) {
        o99 o99Var = new o99(inputStream, j, i);
        this.a = o99Var;
        this.d = new xu4(o99Var, (byte) 5);
        this.b = sn5Var;
        this.c = qn5Var;
    }

    public static String a(byte[] bArr, int i, mn5 mn5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (mn5Var != mn5.d || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = mn5Var.b;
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
            String str = new String(bArr, 0, i, mn5Var.a.name());
            return (str.length() <= 0 || str.charAt(0) != 65279) ? str : str.substring(1);
        } catch (Exception unused) {
            return "";
        }
    }

    public final mn5 b() {
        byte T = this.d.T();
        if (T == 0) {
            return mn5.c;
        }
        if (T == 1) {
            return mn5.d;
        }
        if (T == 2) {
            return mn5.e;
        }
        if (T == 3) {
            return mn5.f;
        }
        throw new nn5(to9.k(T, "Invalid encoding: "));
    }

    public final String c(int i, mn5 mn5Var) {
        if (i > this.a.e()) {
            throw new nn5(to9.k(i, "Could not read fixed-length string of length: "));
        }
        on5 on5Var = (on5) e.get();
        byte[] bArr = on5Var.a;
        if (i > bArr.length) {
            int length = bArr.length << 1;
            while (i > length) {
                length <<= 1;
            }
            bArr = new byte[length];
            on5Var.a = bArr;
        }
        int i2 = 0;
        while (i2 < i) {
            int read = ((m61) this.d.b).read(bArr, i2, i - i2);
            if (read <= 0) {
                throw new EOFException();
            }
            i2 += read;
        }
        return a(bArr, i, mn5Var, true);
    }

    public final String d(int i, mn5 mn5Var) {
        int min = Math.min(i, (int) this.a.e());
        on5 on5Var = (on5) e.get();
        byte[] bArr = on5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            on5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte T = this.d.T();
            bArr[i3] = T;
            if (T != 0 || (mn5Var == mn5.d && i2 == 0 && i3 % 2 != 0)) {
                i2 = 0;
            } else {
                i2++;
                byte b = mn5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, mn5Var, false);
                }
            }
        }
        throw new nn5("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        o99 o99Var = this.a;
        sb.append(o99Var.b);
        sb.append(", ");
        sb.append(o99Var.e());
        sb.append(" left]");
        return sb.toString();
    }
}
