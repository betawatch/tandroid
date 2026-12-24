// default package

import java.io.EOFException;
import java.io.InputStream;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class dq5 {
    public static final qb4 e = new qb4((byte) 1);
    public final nd9 a;
    public final gq5 b;
    public final eq5 c;
    public final gm3 d;

    public dq5(InputStream inputStream, long j, int i, gq5 gq5Var, eq5 eq5Var) {
        nd9 nd9Var = new nd9(inputStream, j, i);
        this.a = nd9Var;
        this.d = new gm3(nd9Var, (byte) 12);
        this.b = gq5Var;
        this.c = eq5Var;
    }

    public static String a(byte[] bArr, int i, aq5 aq5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (aq5Var != aq5.d || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = aq5Var.b;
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
            String str = new String(bArr, 0, i, aq5Var.a.name());
            return (str.length() <= 0 || str.charAt(0) != 65279) ? str : str.substring(1);
        } catch (Exception unused) {
            return "";
        }
    }

    public final aq5 b() {
        byte S = this.d.S();
        if (S == 0) {
            return aq5.c;
        }
        if (S == 1) {
            return aq5.d;
        }
        if (S == 2) {
            return aq5.e;
        }
        if (S == 3) {
            return aq5.f;
        }
        throw new bq5(nu9.k(S, "Invalid encoding: "));
    }

    public final String c(int i, aq5 aq5Var) {
        if (i > this.a.f()) {
            throw new bq5(nu9.k(i, "Could not read fixed-length string of length: "));
        }
        cq5 cq5Var = (cq5) e.get();
        byte[] bArr = cq5Var.a;
        if (i > bArr.length) {
            int length = bArr.length << 1;
            while (i > length) {
                length <<= 1;
            }
            bArr = new byte[length];
            cq5Var.a = bArr;
        }
        int i2 = 0;
        while (i2 < i) {
            int read = ((r61) this.d.b).read(bArr, i2, i - i2);
            if (read <= 0) {
                throw new EOFException();
            }
            i2 += read;
        }
        return a(bArr, i, aq5Var, true);
    }

    public final String d(int i, aq5 aq5Var) {
        int min = Math.min(i, (int) this.a.f());
        cq5 cq5Var = (cq5) e.get();
        byte[] bArr = cq5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            cq5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte S = this.d.S();
            bArr[i3] = S;
            if (S != 0 || (aq5Var == aq5.d && i2 == 0 && i3 % 2 != 0)) {
                i2 = 0;
            } else {
                i2++;
                byte b = aq5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, aq5Var, false);
                }
            }
        }
        throw new bq5("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        nd9 nd9Var = this.a;
        sb.append(nd9Var.b);
        sb.append(", ");
        sb.append(nd9Var.f());
        sb.append(" left]");
        return sb.toString();
    }
}
