// default package

import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class a50 {
    public final hs4 a;
    public final uu5 b;
    public final h2c c;
    public final z57 d;

    public a50(zha zhaVar) {
        this.a = (hs4) zhaVar.b;
        this.b = (uu5) zhaVar.c;
        this.c = (h2c) zhaVar.d;
        this.d = (z57) zhaVar.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a50)) {
            return false;
        }
        a50 a50Var = (a50) obj;
        return this.a.equals(a50Var.a) && Objects.equals(this.b, a50Var.b) && this.c.equals(a50Var.c) && Objects.equals(this.d, a50Var.d);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 961;
        uu5 uu5Var = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (uu5Var == null ? 0 : uu5Var.hashCode())) * 31)) * 31;
        z57 z57Var = this.d;
        return hashCode2 + (z57Var != null ? z57Var.hashCode() : 0);
    }
}
