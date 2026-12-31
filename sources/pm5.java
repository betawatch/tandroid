// default package

import java.io.EOFException;
import java.io.InputStream;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class pm5 {
    public static final na4 e = new na4((byte) 1);
    public final m79 a;
    public final sm5 b;
    public final qm5 c;
    public final bn3 d;

    public pm5(InputStream inputStream, long j, int i, sm5 sm5Var, qm5 qm5Var) {
        m79 m79Var = new m79(inputStream, j, i);
        this.a = m79Var;
        this.d = new bn3(m79Var, (byte) 11);
        this.b = sm5Var;
        this.c = qm5Var;
    }

    public static String a(byte[] bArr, int i, mm5 mm5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (mm5Var != mm5.d || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = mm5Var.b;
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
            String str = new String(bArr, 0, i, mm5Var.a.name());
            return (str.length() <= 0 || str.charAt(0) != 65279) ? str : str.substring(1);
        } catch (Exception unused) {
            return "";
        }
    }

    public final mm5 b() {
        byte u = this.d.u();
        if (u == 0) {
            return mm5.c;
        }
        if (u == 1) {
            return mm5.d;
        }
        if (u == 2) {
            return mm5.e;
        }
        if (u == 3) {
            return mm5.f;
        }
        throw new nm5(loa.k(u, "Invalid encoding: "));
    }

    public final String c(int i, mm5 mm5Var) {
        if (i > this.a.f()) {
            throw new nm5(loa.k(i, "Could not read fixed-length string of length: "));
        }
        om5 om5Var = (om5) e.get();
        byte[] bArr = om5Var.a;
        if (i > bArr.length) {
            int length = bArr.length << 1;
            while (i > length) {
                length <<= 1;
            }
            bArr = new byte[length];
            om5Var.a = bArr;
        }
        int i2 = 0;
        while (i2 < i) {
            int read = ((q61) this.d.b).read(bArr, i2, i - i2);
            if (read <= 0) {
                throw new EOFException();
            }
            i2 += read;
        }
        return a(bArr, i, mm5Var, true);
    }

    public final String d(int i, mm5 mm5Var) {
        int min = Math.min(i, (int) this.a.f());
        om5 om5Var = (om5) e.get();
        byte[] bArr = om5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            om5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte u = this.d.u();
            bArr[i3] = u;
            if (u != 0 || (mm5Var == mm5.d && i2 == 0 && i3 % 2 != 0)) {
                i2 = 0;
            } else {
                i2++;
                byte b = mm5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, mm5Var, false);
                }
            }
        }
        throw new nm5("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        m79 m79Var = this.a;
        sb.append(m79Var.b);
        sb.append(", ");
        sb.append(m79Var.f());
        sb.append(" left]");
        return sb.toString();
    }
}
