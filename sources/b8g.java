// default package

import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class b8g {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public int e;
    public boolean f;
    public byte[] g;

    public static b8g a(int i, String str) {
        b8g b8gVar = new b8g();
        b8gVar.a = true;
        b8gVar.e = 8;
        byte[] bArr = {3, (byte) (i & ws7.d4)};
        if (str == null || str.length() == 0) {
            b8gVar.c(bArr);
            return b8gVar;
        }
        byte[] a = vj7.a(str);
        byte[] bArr2 = new byte[a.length + 2];
        System.arraycopy(bArr, 0, bArr2, 0, 2);
        System.arraycopy(a, 0, bArr2, 2, a.length);
        b8gVar.c(bArr2);
        return b8gVar;
    }

    public final int b() {
        byte[] bArr = this.g;
        if (bArr == null || bArr.length < 2) {
            return 1005;
        }
        return ((bArr[0] & 255) << 8) | (bArr[1] & 255);
    }

    public final void c(byte[] bArr) {
        if (bArr != null && bArr.length == 0) {
            bArr = null;
        }
        this.g = bArr;
    }

    public final String toString() {
        String str;
        StringBuilder t = of4.t("WebSocketFrame(FIN=");
        t.append(this.a ? "1" : "0");
        t.append(",RSV1=");
        t.append(this.b ? "1" : "0");
        t.append(",RSV2=");
        t.append(this.c ? "1" : "0");
        t.append(",RSV3=");
        t.append(this.d ? "1" : "0");
        t.append(",Opcode=");
        int i = this.e;
        SecureRandom secureRandom = vj7.a;
        if (i == 0) {
            str = "CONTINUATION";
        } else if (i == 1) {
            str = "TEXT";
        } else if (i != 2) {
            switch (i) {
                case 8:
                    str = "CLOSE";
                    break;
                case 9:
                    str = "PING";
                    break;
                case 10:
                    str = "PONG";
                    break;
                default:
                    if (1 <= i && i <= 7) {
                        str = String.format("DATA(0x%X)", Integer.valueOf(i));
                        break;
                    } else if (8 <= i && i <= 15) {
                        str = String.format("CONTROL(0x%X)", Integer.valueOf(i));
                        break;
                    } else {
                        str = String.format("0x%X", Integer.valueOf(i));
                        break;
                    }
                    break;
            }
        } else {
            str = "BINARY";
        }
        t.append(str);
        t.append(",Length=");
        byte[] bArr = this.g;
        t.append(bArr == null ? 0 : bArr.length);
        int i2 = this.e;
        String str2 = null;
        if (i2 == 1) {
            t.append(",Payload=");
            if (this.g == null) {
                t.append("null");
            } else if (this.b) {
                t.append("compressed");
            } else {
                t.append("\"");
                byte[] bArr2 = this.g;
                if (bArr2 != null) {
                    try {
                        str2 = new String(bArr2, 0, bArr2.length, "UTF-8");
                    } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                    }
                }
                t.append(str2);
                t.append("\"");
            }
        } else if (i2 == 2) {
            t.append(",Payload=");
            if (this.g == null) {
                t.append("null");
            } else if (this.b) {
                t.append("compressed");
            } else {
                int i3 = 0;
                while (true) {
                    byte[] bArr3 = this.g;
                    if (i3 < bArr3.length) {
                        t.append(String.format("%02X ", Integer.valueOf(bArr3[i3] & 255)));
                        i3++;
                    } else if (bArr3.length != 0) {
                        t.setLength(t.length() - 1);
                    }
                }
            }
        } else if (i2 == 8) {
            t.append(",CloseCode=");
            t.append(b());
            t.append(",Reason=");
            byte[] bArr4 = this.g;
            if (bArr4 != null && bArr4.length >= 3) {
                try {
                    str2 = new String(bArr4, 2, bArr4.length - 2, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused2) {
                }
            }
            if (str2 == null) {
                t.append("null");
            } else {
                qp8.A("\"", str2, "\"", t);
            }
        }
        t.append(")");
        return t.toString();
    }
}
