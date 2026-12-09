// default package

import java.io.EOFException;
import java.io.InputStream;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class to5 {
    public static final db4 e = new db4((byte) 1);
    public final ta9 a;
    public final wo5 b;
    public final uo5 c;
    public final so4 d;

    public to5(InputStream inputStream, long j, int i, wo5 wo5Var, uo5 uo5Var) {
        ta9 ta9Var = new ta9(inputStream, j, i);
        this.a = ta9Var;
        this.d = new so4(ta9Var, (byte) 8);
        this.b = wo5Var;
        this.c = uo5Var;
    }

    public static String a(byte[] bArr, int i, qo5 qo5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (qo5Var != qo5.d || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = qo5Var.b;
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
            String str = new String(bArr, 0, i, qo5Var.a.name());
            return (str.length() <= 0 || str.charAt(0) != 65279) ? str : str.substring(1);
        } catch (Exception unused) {
            return "";
        }
    }

    public final qo5 b() {
        byte K = this.d.K();
        if (K == 0) {
            return qo5.c;
        }
        if (K == 1) {
            return qo5.d;
        }
        if (K == 2) {
            return qo5.e;
        }
        if (K == 3) {
            return qo5.f;
        }
        throw new ro5(op9.k(K, "Invalid encoding: "));
    }

    public final String c(int i, qo5 qo5Var) {
        if (i > this.a.e()) {
            throw new ro5(op9.k(i, "Could not read fixed-length string of length: "));
        }
        so5 so5Var = (so5) e.get();
        byte[] bArr = so5Var.a;
        if (i > bArr.length) {
            int length = bArr.length << 1;
            while (i > length) {
                length <<= 1;
            }
            bArr = new byte[length];
            so5Var.a = bArr;
        }
        int i2 = 0;
        while (i2 < i) {
            int read = ((r61) this.d.b).read(bArr, i2, i - i2);
            if (read <= 0) {
                throw new EOFException();
            }
            i2 += read;
        }
        return a(bArr, i, qo5Var, true);
    }

    public final String d(int i, qo5 qo5Var) {
        int min = Math.min(i, (int) this.a.e());
        so5 so5Var = (so5) e.get();
        byte[] bArr = so5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            so5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte K = this.d.K();
            bArr[i3] = K;
            if (K != 0 || (qo5Var == qo5.d && i2 == 0 && i3 % 2 != 0)) {
                i2 = 0;
            } else {
                i2++;
                byte b = qo5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, qo5Var, false);
                }
            }
        }
        throw new ro5("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        ta9 ta9Var = this.a;
        sb.append(ta9Var.b);
        sb.append(", ");
        sb.append(ta9Var.e());
        sb.append(" left]");
        return sb.toString();
    }
}
