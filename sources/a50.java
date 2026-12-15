// default package

import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class a50 {
    public final is4 a;
    public final vu5 b;
    public final j2c c;
    public final a67 d;

    public a50(aia aiaVar) {
        this.a = (is4) aiaVar.b;
        this.b = (vu5) aiaVar.c;
        this.c = (j2c) aiaVar.d;
        this.d = (a67) aiaVar.e;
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
        vu5 vu5Var = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (vu5Var == null ? 0 : vu5Var.hashCode())) * 31)) * 31;
        a67 a67Var = this.d;
        return hashCode2 + (a67Var != null ? a67Var.hashCode() : 0);
    }
}
