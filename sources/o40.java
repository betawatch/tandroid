// default package

import j$.util.Objects;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class o40 {
    public final dr4 a;
    public final fs5 b;
    public final xxb c;
    public final s37 d;

    public o40(hea heaVar) {
        this.a = (dr4) heaVar.a;
        this.b = (fs5) heaVar.b;
        this.c = (xxb) heaVar.c;
        this.d = (s37) heaVar.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o40)) {
            return false;
        }
        o40 o40Var = (o40) obj;
        return this.a.equals(o40Var.a) && Objects.equals(this.b, o40Var.b) && this.c.equals(o40Var.c) && Objects.equals(this.d, o40Var.d);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 961;
        fs5 fs5Var = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (fs5Var == null ? 0 : fs5Var.hashCode())) * 31)) * 31;
        s37 s37Var = this.d;
        return hashCode2 + (s37Var != null ? s37Var.hashCode() : 0);
    }
}
