// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ik1 extends hn5 implements hk1 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final hn5[] g;

    public ik1(String str, int i, int i2, long j, long j2, hn5[] hn5VarArr) {
        super("CHAP");
        String str2;
        d7i.f(i <= i2);
        this.b = str;
        this.c = i;
        this.d = i2;
        int length = hn5VarArr.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                str2 = null;
                break;
            }
            hn5 hn5Var = hn5VarArr[i3];
            if (hn5Var instanceof nse) {
                nse nseVar = (nse) hn5Var;
                xp5 xp5Var = nseVar.c;
                if (nseVar.a.equals("TIT2") && !xp5Var.isEmpty()) {
                    str2 = (String) xp5Var.get(0);
                    break;
                }
            }
            i3++;
        }
        if (str2 != null) {
            new h06(null, str2);
        }
        this.e = j;
        this.f = j2;
        this.g = hn5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ik1.class != obj.getClass()) {
            return false;
        }
        ik1 ik1Var = (ik1) obj;
        return this.c == ik1Var.c && this.d == ik1Var.d && this.e == ik1Var.e && this.f == ik1Var.f && this.b.equals(ik1Var.b) && Arrays.equals(this.g, ik1Var.g);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((((((527 + this.c) * 31) + this.d) * 31) + ((int) this.e)) * 31) + ((int) this.f)) * 31);
    }
}
