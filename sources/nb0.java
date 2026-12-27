// default package

import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class nb0 extends i43 {
    public final ob0 a;
    public final List b;
    public final List c;
    public final Boolean d;
    public final h43 e;
    public final List f;
    public final int g;

    public nb0(ob0 ob0Var, List list, List list2, Boolean bool, h43 h43Var, List list3, int i) {
        this.a = ob0Var;
        this.b = list;
        this.c = list2;
        this.d = bool;
        this.e = h43Var;
        this.f = list3;
        this.g = i;
    }

    public final mb0 a() {
        mb0 mb0Var = new mb0();
        mb0Var.a = this.a;
        mb0Var.b = this.b;
        mb0Var.c = this.c;
        mb0Var.d = this.d;
        mb0Var.e = this.e;
        mb0Var.f = this.f;
        mb0Var.g = this.g;
        mb0Var.h = (byte) 1;
        return mb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i43)) {
            return false;
        }
        nb0 nb0Var = (nb0) ((i43) obj);
        if (!this.a.equals(nb0Var.a)) {
            return false;
        }
        List list = nb0Var.b;
        List list2 = this.b;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else if (!list2.equals(list)) {
            return false;
        }
        List list3 = nb0Var.c;
        List list4 = this.c;
        if (list4 == null) {
            if (list3 != null) {
                return false;
            }
        } else if (!list4.equals(list3)) {
            return false;
        }
        Boolean bool = nb0Var.d;
        Boolean bool2 = this.d;
        if (bool2 == null) {
            if (bool != null) {
                return false;
            }
        } else if (!bool2.equals(bool)) {
            return false;
        }
        h43 h43Var = nb0Var.e;
        h43 h43Var2 = this.e;
        if (h43Var2 == null) {
            if (h43Var != null) {
                return false;
            }
        } else if (!h43Var2.equals(h43Var)) {
            return false;
        }
        List list5 = nb0Var.f;
        List list6 = this.f;
        if (list6 == null) {
            if (list5 != null) {
                return false;
            }
        } else if (!list6.equals(list5)) {
            return false;
        }
        return this.g == nb0Var.g;
    }

    public final int hashCode() {
        int hashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        List list = this.b;
        int hashCode2 = (hashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.c;
        int hashCode3 = (hashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.d;
        int hashCode4 = (hashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        h43 h43Var = this.e;
        int hashCode5 = (hashCode4 ^ (h43Var == null ? 0 : h43Var.hashCode())) * 1000003;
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
        return ayb.j(sb, this.g, "}");
    }
}
