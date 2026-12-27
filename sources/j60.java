// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class j60 {
    public final cx4 a;
    public final q06 b;
    public final awd c;
    public final xc7 d;

    public j60(ira iraVar) {
        this.a = (cx4) iraVar.b;
        this.b = (q06) iraVar.c;
        this.c = (awd) iraVar.d;
        this.d = (xc7) iraVar.e;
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
        q06 q06Var = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (q06Var == null ? 0 : q06Var.hashCode())) * 31)) * 31;
        xc7 xc7Var = this.d;
        return hashCode2 + (xc7Var != null ? xc7Var.hashCode() : 0);
    }
}
