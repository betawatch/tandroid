// default package

import j$.util.Objects;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class p40 {
    public final er4 a;
    public final gs5 b;
    public final wxb c;
    public final t37 d;

    public p40(hea heaVar) {
        this.a = (er4) heaVar.a;
        this.b = (gs5) heaVar.b;
        this.c = (wxb) heaVar.c;
        this.d = (t37) heaVar.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p40)) {
            return false;
        }
        p40 p40Var = (p40) obj;
        return this.a.equals(p40Var.a) && Objects.equals(this.b, p40Var.b) && this.c.equals(p40Var.c) && Objects.equals(this.d, p40Var.d);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 961;
        gs5 gs5Var = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (gs5Var == null ? 0 : gs5Var.hashCode())) * 31)) * 31;
        t37 t37Var = this.d;
        return hashCode2 + (t37Var != null ? t37Var.hashCode() : 0);
    }
}
