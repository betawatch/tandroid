// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class u50 {
    public final dt4 a;
    public final av5 b;
    public final cne c;
    public final a67 d;

    public u50(fha fhaVar) {
        this.a = (dt4) fhaVar.b;
        this.b = (av5) fhaVar.c;
        this.c = (cne) fhaVar.d;
        this.d = (a67) fhaVar.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u50)) {
            return false;
        }
        u50 u50Var = (u50) obj;
        return this.a.equals(u50Var.a) && Objects.equals(this.b, u50Var.b) && this.c.equals(u50Var.c) && Objects.equals(this.d, u50Var.d);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 961;
        av5 av5Var = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (av5Var == null ? 0 : av5Var.hashCode())) * 31)) * 31;
        a67 a67Var = this.d;
        return hashCode2 + (a67Var != null ? a67Var.hashCode() : 0);
    }
}
