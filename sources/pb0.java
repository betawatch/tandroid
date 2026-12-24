// default package

import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class pb0 extends q43 {
    public final qb0 a;
    public final List b;
    public final List c;
    public final Boolean d;
    public final p43 e;
    public final List f;
    public final int g;

    public pb0(qb0 qb0Var, List list, List list2, Boolean bool, p43 p43Var, List list3, int i) {
        this.a = qb0Var;
        this.b = list;
        this.c = list2;
        this.d = bool;
        this.e = p43Var;
        this.f = list3;
        this.g = i;
    }

    public final ob0 a() {
        ob0 ob0Var = new ob0();
        ob0Var.a = this.a;
        ob0Var.b = this.b;
        ob0Var.c = this.c;
        ob0Var.d = this.d;
        ob0Var.e = this.e;
        ob0Var.f = this.f;
        ob0Var.g = this.g;
        ob0Var.h = (byte) 1;
        return ob0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q43)) {
            return false;
        }
        pb0 pb0Var = (pb0) ((q43) obj);
        if (!this.a.equals(pb0Var.a)) {
            return false;
        }
        List list = pb0Var.b;
        List list2 = this.b;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else if (!list2.equals(list)) {
            return false;
        }
        List list3 = pb0Var.c;
        List list4 = this.c;
        if (list4 == null) {
            if (list3 != null) {
                return false;
            }
        } else if (!list4.equals(list3)) {
            return false;
        }
        Boolean bool = pb0Var.d;
        Boolean bool2 = this.d;
        if (bool2 == null) {
            if (bool != null) {
                return false;
            }
        } else if (!bool2.equals(bool)) {
            return false;
        }
        p43 p43Var = pb0Var.e;
        p43 p43Var2 = this.e;
        if (p43Var2 == null) {
            if (p43Var != null) {
                return false;
            }
        } else if (!p43Var2.equals(p43Var)) {
            return false;
        }
        List list5 = pb0Var.f;
        List list6 = this.f;
        if (list6 == null) {
            if (list5 != null) {
                return false;
            }
        } else if (!list6.equals(list5)) {
            return false;
        }
        return this.g == pb0Var.g;
    }

    public final int hashCode() {
        int hashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        List list = this.b;
        int hashCode2 = (hashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.c;
        int hashCode3 = (hashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.d;
        int hashCode4 = (hashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        p43 p43Var = this.e;
        int hashCode5 = (hashCode4 ^ (p43Var == null ? 0 : p43Var.hashCode())) * 1000003;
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
        return xyb.i(sb, this.g, "}");
    }
}
