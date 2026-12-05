// default package

import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class p40 {
    public final mr4 a;
    public final ns5 b;
    public final nzb c;
    public final d47 d;

    public p40(ofa ofaVar) {
        this.a = (mr4) ofaVar.a;
        this.b = (ns5) ofaVar.b;
        this.c = (nzb) ofaVar.c;
        this.d = (d47) ofaVar.d;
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
        ns5 ns5Var = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (ns5Var == null ? 0 : ns5Var.hashCode())) * 31)) * 31;
        d47 d47Var = this.d;
        return hashCode2 + (d47Var != null ? d47Var.hashCode() : 0);
    }
}
