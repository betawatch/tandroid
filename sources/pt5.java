// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pt5 {
    public final bx4 a;
    public final String b;
    public final String c;

    public pt5(bx4 bx4Var, String str, String str2) {
        ax4 a = bx4Var.a();
        a.a = null;
        a.l = null;
        this.a = new bx4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pt5)) {
            return false;
        }
        pt5 pt5Var = (pt5) obj;
        return this.a.equals(pt5Var.a) && Objects.equals(this.b, pt5Var.b) && Objects.equals(this.c, pt5Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
