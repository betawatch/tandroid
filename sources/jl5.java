// default package

import java.io.EOFException;
import java.io.InputStream;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class jl5 {
    public static final g94 e = new g94((byte) 1);
    public final a69 a;
    public final ml5 b;
    public final kl5 c;
    public final yj3 d;

    public jl5(InputStream inputStream, long j, int i, ml5 ml5Var, kl5 kl5Var) {
        a69 a69Var = new a69(inputStream, j, i);
        this.a = a69Var;
        this.d = new yj3(a69Var, (byte) 11);
        this.b = ml5Var;
        this.c = kl5Var;
    }

    public static String a(byte[] bArr, int i, gl5 gl5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (gl5Var != gl5.d || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = gl5Var.b;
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
            String str = new String(bArr, 0, i, gl5Var.a.name());
            return (str.length() <= 0 || str.charAt(0) != 65279) ? str : str.substring(1);
        } catch (Exception unused) {
            return "";
        }
    }

    public final gl5 b() {
        byte H = this.d.H();
        if (H == 0) {
            return gl5.c;
        }
        if (H == 1) {
            return gl5.d;
        }
        if (H == 2) {
            return gl5.e;
        }
        if (H == 3) {
            return gl5.f;
        }
        throw new hl5(jl9.j(H, "Invalid encoding: "));
    }

    public final String c(int i, gl5 gl5Var) {
        if (i > this.a.e()) {
            throw new hl5(jl9.j(i, "Could not read fixed-length string of length: "));
        }
        il5 il5Var = (il5) e.get();
        byte[] bArr = il5Var.a;
        if (i > bArr.length) {
            int length = bArr.length << 1;
            while (i > length) {
                length <<= 1;
            }
            bArr = new byte[length];
            il5Var.a = bArr;
        }
        int i2 = 0;
        while (i2 < i) {
            int read = ((j51) this.d.b).read(bArr, i2, i - i2);
            if (read <= 0) {
                throw new EOFException();
            }
            i2 += read;
        }
        return a(bArr, i, gl5Var, true);
    }

    public final String d(int i, gl5 gl5Var) {
        int min = Math.min(i, (int) this.a.e());
        il5 il5Var = (il5) e.get();
        byte[] bArr = il5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            il5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte H = this.d.H();
            bArr[i3] = H;
            if (H != 0 || (gl5Var == gl5.d && i2 == 0 && i3 % 2 != 0)) {
                i2 = 0;
            } else {
                i2++;
                byte b = gl5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, gl5Var, false);
                }
            }
        }
        throw new hl5("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        a69 a69Var = this.a;
        sb.append(a69Var.b);
        sb.append(", ");
        sb.append(a69Var.e());
        sb.append(" left]");
        return sb.toString();
    }
}
