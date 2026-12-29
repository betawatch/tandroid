// default package

import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class il1 extends ms5 implements hl1 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final ms5[] g;

    public il1(String str, int i, int i2, long j, long j2, ms5[] ms5VarArr) {
        super("CHAP");
        String str2;
        wyh.f(i <= i2);
        this.b = str;
        this.c = i;
        this.d = i2;
        int length = ms5VarArr.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                str2 = null;
                break;
            }
            ms5 ms5Var = ms5VarArr[i3];
            if (ms5Var instanceof gje) {
                gje gjeVar = (gje) ms5Var;
                fv5 fv5Var = gjeVar.c;
                if (gjeVar.a.equals("TIT2") && !fv5Var.isEmpty()) {
                    str2 = (String) fv5Var.get(0);
                    break;
                }
            }
            i3++;
        }
        if (str2 != null) {
            new v56(null, str2);
        }
        this.e = j;
        this.f = j2;
        this.g = ms5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || il1.class != obj.getClass()) {
            return false;
        }
        il1 il1Var = (il1) obj;
        return this.c == il1Var.c && this.d == il1Var.d && this.e == il1Var.e && this.f == il1Var.f && this.b.equals(il1Var.b) && Arrays.equals(this.g, il1Var.g);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((((((527 + this.c) * 31) + this.d) * 31) + ((int) this.e)) * 31) + ((int) this.f)) * 31);
    }
}
