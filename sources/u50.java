// default package

import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class u50 {
    public final et4 a;
    public final cv5 b;
    public final dqe c;
    public final h77 d;

    public u50(zia ziaVar) {
        this.a = (et4) ziaVar.b;
        this.b = (cv5) ziaVar.c;
        this.c = (dqe) ziaVar.d;
        this.d = (h77) ziaVar.e;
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
        cv5 cv5Var = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (cv5Var == null ? 0 : cv5Var.hashCode())) * 31)) * 31;
        h77 h77Var = this.d;
        return hashCode2 + (h77Var != null ? h77Var.hashCode() : 0);
    }
}
