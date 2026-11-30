// default package

import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class r30 {
    public final np4 a;
    public final oq5 b;
    public final xvb c;
    public final a27 d;

    public r30(nca ncaVar) {
        this.a = (np4) ncaVar.a;
        this.b = (oq5) ncaVar.b;
        this.c = (xvb) ncaVar.c;
        this.d = (a27) ncaVar.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r30)) {
            return false;
        }
        r30 r30Var = (r30) obj;
        return this.a.equals(r30Var.a) && Objects.equals(this.b, r30Var.b) && this.c.equals(r30Var.c) && Objects.equals(this.d, r30Var.d);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 961;
        oq5 oq5Var = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (oq5Var == null ? 0 : oq5Var.hashCode())) * 31)) * 31;
        a27 a27Var = this.d;
        return hashCode2 + (a27Var != null ? a27Var.hashCode() : 0);
    }
}
