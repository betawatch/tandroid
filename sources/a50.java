// default package

import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class a50 {
    public final fs4 a;
    public final su5 b;
    public final a2c c;
    public final w57 d;

    public a50(wha whaVar) {
        this.a = (fs4) whaVar.b;
        this.b = (su5) whaVar.c;
        this.c = (a2c) whaVar.d;
        this.d = (w57) whaVar.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a50)) {
            return false;
        }
        a50 a50Var = (a50) obj;
        return this.a.equals(a50Var.a) && Objects.equals(this.b, a50Var.b) && this.c.equals(a50Var.c) && Objects.equals(this.d, a50Var.d);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 961;
        su5 su5Var = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (su5Var == null ? 0 : su5Var.hashCode())) * 31)) * 31;
        w57 w57Var = this.d;
        return hashCode2 + (w57Var != null ? w57Var.hashCode() : 0);
    }
}
