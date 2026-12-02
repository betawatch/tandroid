// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class tk1 extends rp5 implements sk1 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final rp5[] g;

    public tk1(String str, int i, int i2, long j, long j2, rp5[] rp5VarArr) {
        super("CHAP");
        String str2;
        w2f.f(i <= i2);
        this.b = str;
        this.c = i;
        this.d = i2;
        int length = rp5VarArr.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                str2 = null;
                break;
            }
            rp5 rp5Var = rp5VarArr[i3];
            if (rp5Var instanceof hrb) {
                hrb hrbVar = (hrb) rp5Var;
                js5 js5Var = hrbVar.c;
                if (hrbVar.a.equals("TIT2") && !js5Var.isEmpty()) {
                    str2 = (String) js5Var.get(0);
                    break;
                }
            }
            i3++;
        }
        if (str2 != null) {
            new u26(null, str2);
        }
        this.e = j;
        this.f = j2;
        this.g = rp5VarArr;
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
