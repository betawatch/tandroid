// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class a50 {
    public final is4 a;
    public final xu5 b;
    public final l2c c;
    public final c67 d;

    public a50(cia ciaVar) {
        this.a = (is4) ciaVar.b;
        this.b = (xu5) ciaVar.c;
        this.c = (l2c) ciaVar.d;
        this.d = (c67) ciaVar.e;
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
        xu5 xu5Var = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (xu5Var == null ? 0 : xu5Var.hashCode())) * 31)) * 31;
        c67 c67Var = this.d;
        return hashCode2 + (c67Var != null ? c67Var.hashCode() : 0);
    }
}
