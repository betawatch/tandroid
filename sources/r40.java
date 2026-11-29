// default package

import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class r40 {
    public final np4 a;
    public final gq5 b;
    public final cvb c;
    public final s17 d;

    public r40(nba nbaVar) {
        this.a = (np4) nbaVar.a;
        this.b = (gq5) nbaVar.b;
        this.c = (cvb) nbaVar.c;
        this.d = (s17) nbaVar.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r40)) {
            return false;
        }
        r40 r40Var = (r40) obj;
        return this.a.equals(r40Var.a) && Objects.equals(this.b, r40Var.b) && this.c.equals(r40Var.c) && Objects.equals(this.d, r40Var.d);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 961;
        gq5 gq5Var = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (gq5Var == null ? 0 : gq5Var.hashCode())) * 31)) * 31;
        s17 s17Var = this.d;
        return hashCode2 + (s17Var != null ? s17Var.hashCode() : 0);
    }
}
