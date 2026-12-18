// default package

import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pa0 extends n33 {
    public final qa0 a;
    public final List b;
    public final List c;
    public final Boolean d;
    public final m33 e;
    public final List f;
    public final int g;

    public pa0(qa0 qa0Var, List list, List list2, Boolean bool, m33 m33Var, List list3, int i) {
        this.a = qa0Var;
        this.b = list;
        this.c = list2;
        this.d = bool;
        this.e = m33Var;
        this.f = list3;
        this.g = i;
    }

    public final oa0 a() {
        oa0 oa0Var = new oa0();
        oa0Var.a = this.a;
        oa0Var.b = this.b;
        oa0Var.c = this.c;
        oa0Var.d = this.d;
        oa0Var.e = this.e;
        oa0Var.f = this.f;
        oa0Var.g = this.g;
        oa0Var.h = (byte) 1;
        return oa0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n33)) {
            return false;
        }
        pa0 pa0Var = (pa0) ((n33) obj);
        if (!this.a.equals(pa0Var.a)) {
            return false;
        }
        List list = pa0Var.b;
        List list2 = this.b;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else if (!list2.equals(list)) {
            return false;
        }
        List list3 = pa0Var.c;
        List list4 = this.c;
        if (list4 == null) {
            if (list3 != null) {
                return false;
            }
        } else if (!list4.equals(list3)) {
            return false;
        }
        Boolean bool = pa0Var.d;
        Boolean bool2 = this.d;
        if (bool2 == null) {
            if (bool != null) {
                return false;
            }
        } else if (!bool2.equals(bool)) {
            return false;
        }
        m33 m33Var = pa0Var.e;
        m33 m33Var2 = this.e;
        if (m33Var2 == null) {
            if (m33Var != null) {
                return false;
            }
        } else if (!m33Var2.equals(m33Var)) {
            return false;
        }
        List list5 = pa0Var.f;
        List list6 = this.f;
        if (list6 == null) {
            if (list5 != null) {
                return false;
            }
        } else if (!list6.equals(list5)) {
            return false;
        }
        return this.g == pa0Var.g;
    }

    public final int hashCode() {
        int hashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        List list = this.b;
        int hashCode2 = (hashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.c;
        int hashCode3 = (hashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.d;
        int hashCode4 = (hashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        m33 m33Var = this.e;
        int hashCode5 = (hashCode4 ^ (m33Var == null ? 0 : m33Var.hashCode())) * 1000003;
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
        return cyb.h(sb, this.g, "}");
    }
}
