// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tm1 extends xx5 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final xx5[] f;

    public tm1(String str, boolean z, boolean z2, String[] strArr, xx5[] xx5VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = xx5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || tm1.class != obj.getClass()) {
            return false;
        }
        tm1 tm1Var = (tm1) obj;
        return this.c == tm1Var.c && this.d == tm1Var.d && this.b.equals(tm1Var.b) && Arrays.equals(this.e, tm1Var.e) && Arrays.equals(this.f, tm1Var.f);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((527 + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31);
    }
}
