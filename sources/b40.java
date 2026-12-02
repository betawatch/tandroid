// default package

import j$.util.Objects;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class b40 {
    public final jq4 a;
    public final kr5 b;
    public final exb c;
    public final y27 d;

    public b40(sda sdaVar) {
        this.a = (jq4) sdaVar.a;
        this.b = (kr5) sdaVar.b;
        this.c = (exb) sdaVar.c;
        this.d = (y27) sdaVar.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b40)) {
            return false;
        }
        b40 b40Var = (b40) obj;
        return this.a.equals(b40Var.a) && Objects.equals(this.b, b40Var.b) && this.c.equals(b40Var.c) && Objects.equals(this.d, b40Var.d);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 961;
        kr5 kr5Var = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (kr5Var == null ? 0 : kr5Var.hashCode())) * 31)) * 31;
        y27 y27Var = this.d;
        return hashCode2 + (y27Var != null ? y27Var.hashCode() : 0);
    }
}
