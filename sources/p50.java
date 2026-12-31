// default package

import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class p50 {
    public final qq4 a;
    public final sr5 b;
    public final zye c;
    public final k37 d;

    public p50(sca scaVar) {
        this.a = (qq4) scaVar.b;
        this.b = (sr5) scaVar.c;
        this.c = (zye) scaVar.d;
        this.d = (k37) scaVar.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p50)) {
            return false;
        }
        p50 p50Var = (p50) obj;
        return this.a.equals(p50Var.a) && Objects.equals(this.b, p50Var.b) && this.c.equals(p50Var.c) && Objects.equals(this.d, p50Var.d);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 961;
        sr5 sr5Var = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (sr5Var == null ? 0 : sr5Var.hashCode())) * 31)) * 31;
        k37 k37Var = this.d;
        return hashCode2 + (k37Var != null ? k37Var.hashCode() : 0);
    }
}
