// default package

import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class o40 {
    public final cr4 a;
    public final es5 b;
    public final wxb c;
    public final r37 d;

    public o40(gea geaVar) {
        this.a = (cr4) geaVar.a;
        this.b = (es5) geaVar.b;
        this.c = (wxb) geaVar.c;
        this.d = (r37) geaVar.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o40)) {
            return false;
        }
        o40 o40Var = (o40) obj;
        return this.a.equals(o40Var.a) && Objects.equals(this.b, o40Var.b) && this.c.equals(o40Var.c) && Objects.equals(this.d, o40Var.d);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 961;
        es5 es5Var = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (es5Var == null ? 0 : es5Var.hashCode())) * 31)) * 31;
        r37 r37Var = this.d;
        return hashCode2 + (r37Var != null ? r37Var.hashCode() : 0);
    }
}
