// default package

import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class l50 {
    public final ew4 a;
    public final rz5 b;
    public final uac c;
    public final sb7 d;

    public l50(zpa zpaVar) {
        this.a = (ew4) zpaVar.b;
        this.b = (rz5) zpaVar.c;
        this.c = (uac) zpaVar.d;
        this.d = (sb7) zpaVar.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l50)) {
            return false;
        }
        l50 l50Var = (l50) obj;
        return this.a.equals(l50Var.a) && Objects.equals(this.b, l50Var.b) && this.c.equals(l50Var.c) && Objects.equals(this.d, l50Var.d);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 961;
        rz5 rz5Var = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (rz5Var == null ? 0 : rz5Var.hashCode())) * 31)) * 31;
        sb7 sb7Var = this.d;
        return hashCode2 + (sb7Var != null ? sb7Var.hashCode() : 0);
    }
}
