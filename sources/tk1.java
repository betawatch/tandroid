// default package

import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class tk1 extends zp5 implements sk1 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final zp5[] g;

    public tk1(String str, int i, int i2, long j, long j2, zp5[] zp5VarArr) {
        super("CHAP");
        String str2;
        q4f.f(i <= i2);
        this.b = str;
        this.c = i;
        this.d = i2;
        int length = zp5VarArr.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                str2 = null;
                break;
            }
            zp5 zp5Var = zp5VarArr[i3];
            if (zp5Var instanceof usb) {
                usb usbVar = (usb) zp5Var;
                rs5 rs5Var = usbVar.c;
                if (usbVar.a.equals("TIT2") && !rs5Var.isEmpty()) {
                    str2 = (String) rs5Var.get(0);
                    break;
                }
            }
            i3++;
        }
        if (str2 != null) {
            new e36(null, str2);
        }
        this.e = j;
        this.f = j2;
        this.g = zp5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || tk1.class != obj.getClass()) {
            return false;
        }
        tk1 tk1Var = (tk1) obj;
        return this.c == tk1Var.c && this.d == tk1Var.d && this.e == tk1Var.e && this.f == tk1Var.f && this.b.equals(tk1Var.b) && Arrays.equals(this.g, tk1Var.g);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((((((527 + this.c) * 31) + this.d) * 31) + ((int) this.e)) * 31) + ((int) this.f)) * 31);
    }
}
