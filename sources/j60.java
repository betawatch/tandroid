// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class j60 {
    public final bx4 a;
    public final o06 b;
    public final nud c;
    public final jc7 d;

    public j60(jqa jqaVar) {
        this.a = (bx4) jqaVar.b;
        this.b = (o06) jqaVar.c;
        this.c = (nud) jqaVar.d;
        this.d = (jc7) jqaVar.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j60)) {
            return false;
        }
        j60 j60Var = (j60) obj;
        return this.a.equals(j60Var.a) && Objects.equals(this.b, j60Var.b) && this.c.equals(j60Var.c) && Objects.equals(this.d, j60Var.d);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 961;
        o06 o06Var = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (o06Var == null ? 0 : o06Var.hashCode())) * 31)) * 31;
        jc7 jc7Var = this.d;
        return hashCode2 + (jc7Var != null ? jc7Var.hashCode() : 0);
    }
}
