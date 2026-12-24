// default package

import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class l60 {
    public final ix4 a;
    public final y06 b;
    public final wcc c;
    public final fd7 d;

    public l60(qra qraVar) {
        this.a = (ix4) qraVar.b;
        this.b = (y06) qraVar.c;
        this.c = (wcc) qraVar.d;
        this.d = (fd7) qraVar.e;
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
        y06 y06Var = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (y06Var == null ? 0 : y06Var.hashCode())) * 31)) * 31;
        fd7 fd7Var = this.d;
        return hashCode2 + (fd7Var != null ? fd7Var.hashCode() : 0);
    }
}
