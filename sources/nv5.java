// default package

import java.io.EOFException;
import java.io.InputStream;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class nv5 {
    public static final ig4 e = new ig4((byte) 1);
    public final hj9 a;
    public final qv5 b;
    public final ov5 c;
    public final mo4 d;

    public nv5(InputStream inputStream, long j, int i, qv5 qv5Var, ov5 ov5Var) {
        hj9 hj9Var = new hj9(inputStream, j, i);
        this.a = hj9Var;
        this.d = new mo4(hj9Var, (byte) 9);
        this.b = qv5Var;
        this.c = ov5Var;
    }

    public static String a(byte[] bArr, int i, kv5 kv5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (kv5Var != kv5.d || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = kv5Var.b;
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
            String str = new String(bArr, 0, i, kv5Var.a.name());
            return (str.length() <= 0 || str.charAt(0) != 65279) ? str : str.substring(1);
        } catch (Exception unused) {
            return "";
        }
    }

    public final kv5 b() {
        byte H = this.d.H();
        if (H == 0) {
            return kv5.c;
        }
        if (H == 1) {
            return kv5.d;
        }
        if (H == 2) {
            return kv5.e;
        }
        if (H == 3) {
            return kv5.f;
        }
        throw new lv5(bxb.i(H, "Invalid encoding: "));
    }

    public final String c(int i, kv5 kv5Var) {
        if (i > this.a.f()) {
            throw new lv5(bxb.i(i, "Could not read fixed-length string of length: "));
        }
        mv5 mv5Var = (mv5) e.get();
        byte[] bArr = mv5Var.a;
        if (i > bArr.length) {
            int length = bArr.length << 1;
            while (i > length) {
                length <<= 1;
            }
            bArr = new byte[length];
            mv5Var.a = bArr;
        }
        int i2 = 0;
        while (i2 < i) {
            int read = ((j81) this.d.b).read(bArr, i2, i - i2);
            if (read <= 0) {
                throw new EOFException();
            }
            i2 += read;
        }
        return a(bArr, i, kv5Var, true);
    }

    public final String d(int i, kv5 kv5Var) {
        int min = Math.min(i, (int) this.a.f());
        mv5 mv5Var = (mv5) e.get();
        byte[] bArr = mv5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            mv5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte H = this.d.H();
            bArr[i3] = H;
            if (H != 0 || (kv5Var == kv5.d && i2 == 0 && i3 % 2 != 0)) {
                i2 = 0;
            } else {
                i2++;
                byte b = kv5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, kv5Var, false);
                }
            }
        }
        throw new lv5("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        hj9 hj9Var = this.a;
        sb.append(hj9Var.b);
        sb.append(", ");
        sb.append(hj9Var.f());
        sb.append(" left]");
        return sb.toString();
    }
}
