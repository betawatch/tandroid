// default package

import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class u40 {
    public final or4 a;
    public final us5 b;
    public final uzb c;
    public final j47 d;

    public u40(zfa zfaVar) {
        this.a = (or4) zfaVar.a;
        this.b = (us5) zfaVar.b;
        this.c = (uzb) zfaVar.c;
        this.d = (j47) zfaVar.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u40)) {
            return false;
        }
        u40 u40Var = (u40) obj;
        return this.a.equals(u40Var.a) && Objects.equals(this.b, u40Var.b) && this.c.equals(u40Var.c) && Objects.equals(this.d, u40Var.d);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 961;
        us5 us5Var = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (us5Var == null ? 0 : us5Var.hashCode())) * 31)) * 31;
        j47 j47Var = this.d;
        return hashCode2 + (j47Var != null ? j47Var.hashCode() : 0);
    }
}
