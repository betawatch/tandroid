// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ik1 extends wo5 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final wo5[] f;

    public ik1(String str, boolean z, boolean z2, String[] strArr, wo5[] wo5VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = wo5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ik1.class != obj.getClass()) {
            return false;
        }
        ik1 ik1Var = (ik1) obj;
        return this.c == ik1Var.c && this.d == ik1Var.d && this.b.equals(ik1Var.b) && Arrays.equals(this.e, ik1Var.e) && Arrays.equals(this.f, ik1Var.f);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((527 + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31);
    }
}
