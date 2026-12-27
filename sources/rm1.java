// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rm1 extends xx5 implements qm1 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final xx5[] g;

    public rm1(String str, int i, int i2, long j, long j2, xx5[] xx5VarArr) {
        super("CHAP");
        String str2;
        v2h.f(i <= i2);
        this.b = str;
        this.c = i;
        this.d = i2;
        int length = xx5VarArr.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                str2 = null;
                break;
            }
            xx5 xx5Var = xx5VarArr[i3];
            if (xx5Var instanceof pnd) {
                pnd pndVar = (pnd) xx5Var;
                r06 r06Var = pndVar.c;
                if (pndVar.a.equals("TIT2") && !r06Var.isEmpty()) {
                    str2 = (String) r06Var.get(0);
                    break;
                }
            }
            i3++;
        }
        if (str2 != null) {
            new qb6(null, str2);
        }
        this.e = j;
        this.f = j2;
        this.g = xx5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rm1.class != obj.getClass()) {
            return false;
        }
        rm1 rm1Var = (rm1) obj;
        return this.c == rm1Var.c && this.d == rm1Var.d && this.e == rm1Var.e && this.f == rm1Var.f && this.b.equals(rm1Var.b) && Arrays.equals(this.g, rm1Var.g);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((((((527 + this.c) * 31) + this.d) * 31) + ((int) this.e)) * 31) + ((int) this.f)) * 31);
    }
}
