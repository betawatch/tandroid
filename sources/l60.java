// default package

import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class l60 {
    public final gx4 a;
    public final u06 b;
    public final lbc c;
    public final qc7 d;

    public l60(qqa qqaVar) {
        this.a = (gx4) qqaVar.b;
        this.b = (u06) qqaVar.c;
        this.c = (lbc) qqaVar.d;
        this.d = (qc7) qqaVar.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l60)) {
            return false;
        }
        l60 l60Var = (l60) obj;
        return this.a.equals(l60Var.a) && Objects.equals(this.b, l60Var.b) && this.c.equals(l60Var.c) && Objects.equals(this.d, l60Var.d);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 961;
        u06 u06Var = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (u06Var == null ? 0 : u06Var.hashCode())) * 31)) * 31;
        qc7 qc7Var = this.d;
        return hashCode2 + (qc7Var != null ? qc7Var.hashCode() : 0);
    }
}
