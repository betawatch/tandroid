// default package

import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class f90 extends v03 {
    public final g90 a;
    public final List b;
    public final List c;
    public final Boolean d;
    public final u03 e;
    public final List f;
    public final int g;

    public f90(g90 g90Var, List list, List list2, Boolean bool, u03 u03Var, List list3, int i) {
        this.a = g90Var;
        this.b = list;
        this.c = list2;
        this.d = bool;
        this.e = u03Var;
        this.f = list3;
        this.g = i;
    }

    public final e90 a() {
        e90 e90Var = new e90();
        e90Var.a = this.a;
        e90Var.b = this.b;
        e90Var.c = this.c;
        e90Var.d = this.d;
        e90Var.e = this.e;
        e90Var.f = this.f;
        e90Var.g = this.g;
        e90Var.h = (byte) 1;
        return e90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v03)) {
            return false;
        }
        f90 f90Var = (f90) ((v03) obj);
        if (!this.a.equals(f90Var.a)) {
            return false;
        }
        List list = f90Var.b;
        List list2 = this.b;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else if (!list2.equals(list)) {
            return false;
        }
        List list3 = f90Var.c;
        List list4 = this.c;
        if (list4 == null) {
            if (list3 != null) {
                return false;
            }
        } else if (!list4.equals(list3)) {
            return false;
        }
        Boolean bool = f90Var.d;
        Boolean bool2 = this.d;
        if (bool2 == null) {
            if (bool != null) {
                return false;
            }
        } else if (!bool2.equals(bool)) {
            return false;
        }
        u03 u03Var = f90Var.e;
        u03 u03Var2 = this.e;
        if (u03Var2 == null) {
            if (u03Var != null) {
                return false;
            }
        } else if (!u03Var2.equals(u03Var)) {
            return false;
        }
        List list5 = f90Var.f;
        List list6 = this.f;
        if (list6 == null) {
            if (list5 != null) {
                return false;
            }
        } else if (!list6.equals(list5)) {
            return false;
        }
        return this.g == f90Var.g;
    }

    public final int hashCode() {
        int hashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        List list = this.b;
        int hashCode2 = (hashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.c;
        int hashCode3 = (hashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.d;
        int hashCode4 = (hashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        u03 u03Var = this.e;
        int hashCode5 = (hashCode4 ^ (u03Var == null ? 0 : u03Var.hashCode())) * 1000003;
        List list3 = this.f;
        return ((hashCode5 ^ (list3 != null ? list3.hashCode() : 0)) * 1000003) ^ this.g;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Application{execution=");
        sb.append(this.a);
        sb.append(", customAttributes=");
        sb.append(this.b);
        sb.append(", internalKeys=");
        sb.append(this.c);
        sb.append(", background=");
        sb.append(this.d);
        sb.append(", currentProcessDetails=");
        sb.append(this.e);
        sb.append(", appProcessDetails=");
        sb.append(this.f);
        sb.append(", uiOrientation=");
        return nm9.k(sb, this.g, "}");
    }
}
