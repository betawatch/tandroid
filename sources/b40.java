// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class b40 {
    public final kq4 a;
    public final lr5 b;
    public final cxb c;
    public final z27 d;

    public b40(rda rdaVar) {
        this.a = (kq4) rdaVar.a;
        this.b = (lr5) rdaVar.b;
        this.c = (cxb) rdaVar.c;
        this.d = (z27) rdaVar.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b40)) {
            return false;
        }
        b40 b40Var = (b40) obj;
        return this.a.equals(b40Var.a) && Objects.equals(this.b, b40Var.b) && this.c.equals(b40Var.c) && Objects.equals(this.d, b40Var.d);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 961;
        lr5 lr5Var = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (lr5Var == null ? 0 : lr5Var.hashCode())) * 31)) * 31;
        z27 z27Var = this.d;
        return hashCode2 + (z27Var != null ? z27Var.hashCode() : 0);
    }
}
