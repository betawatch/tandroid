// default package

import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ea0 extends i23 {
    public final fa0 a;
    public final List b;
    public final List c;
    public final Boolean d;
    public final h23 e;
    public final List f;
    public final int g;

    public ea0(fa0 fa0Var, List list, List list2, Boolean bool, h23 h23Var, List list3, int i) {
        this.a = fa0Var;
        this.b = list;
        this.c = list2;
        this.d = bool;
        this.e = h23Var;
        this.f = list3;
        this.g = i;
    }

    public final da0 a() {
        da0 da0Var = new da0();
        da0Var.a = this.a;
        da0Var.b = this.b;
        da0Var.c = this.c;
        da0Var.d = this.d;
        da0Var.e = this.e;
        da0Var.f = this.f;
        da0Var.g = this.g;
        da0Var.h = (byte) 1;
        return da0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i23)) {
            return false;
        }
        ea0 ea0Var = (ea0) ((i23) obj);
        if (!this.a.equals(ea0Var.a)) {
            return false;
        }
        List list = ea0Var.b;
        List list2 = this.b;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else if (!list2.equals(list)) {
            return false;
        }
        List list3 = ea0Var.c;
        List list4 = this.c;
        if (list4 == null) {
            if (list3 != null) {
                return false;
            }
        } else if (!list4.equals(list3)) {
            return false;
        }
        Boolean bool = ea0Var.d;
        Boolean bool2 = this.d;
        if (bool2 == null) {
            if (bool != null) {
                return false;
            }
        } else if (!bool2.equals(bool)) {
            return false;
        }
        h23 h23Var = ea0Var.e;
        h23 h23Var2 = this.e;
        if (h23Var2 == null) {
            if (h23Var != null) {
                return false;
            }
        } else if (!h23Var2.equals(h23Var)) {
            return false;
        }
        List list5 = ea0Var.f;
        List list6 = this.f;
        if (list6 == null) {
            if (list5 != null) {
                return false;
            }
        } else if (!list6.equals(list5)) {
            return false;
        }
        return this.g == ea0Var.g;
    }

    public final int hashCode() {
        int hashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        List list = this.b;
        int hashCode2 = (hashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.c;
        int hashCode3 = (hashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.d;
        int hashCode4 = (hashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        h23 h23Var = this.e;
        int hashCode5 = (hashCode4 ^ (h23Var == null ? 0 : h23Var.hashCode())) * 1000003;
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
        return ms9.k(sb, this.g, "}");
    }
}
