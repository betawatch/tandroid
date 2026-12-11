// default package

import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class da0 extends w13 {
    public final ea0 a;
    public final List b;
    public final List c;
    public final Boolean d;
    public final v13 e;
    public final List f;
    public final int g;

    public da0(ea0 ea0Var, List list, List list2, Boolean bool, v13 v13Var, List list3, int i) {
        this.a = ea0Var;
        this.b = list;
        this.c = list2;
        this.d = bool;
        this.e = v13Var;
        this.f = list3;
        this.g = i;
    }

    public final ca0 a() {
        ca0 ca0Var = new ca0();
        ca0Var.a = this.a;
        ca0Var.b = this.b;
        ca0Var.c = this.c;
        ca0Var.d = this.d;
        ca0Var.e = this.e;
        ca0Var.f = this.f;
        ca0Var.g = this.g;
        ca0Var.h = (byte) 1;
        return ca0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w13)) {
            return false;
        }
        da0 da0Var = (da0) ((w13) obj);
        if (!this.a.equals(da0Var.a)) {
            return false;
        }
        List list = da0Var.b;
        List list2 = this.b;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else if (!list2.equals(list)) {
            return false;
        }
        List list3 = da0Var.c;
        List list4 = this.c;
        if (list4 == null) {
            if (list3 != null) {
                return false;
            }
        } else if (!list4.equals(list3)) {
            return false;
        }
        Boolean bool = da0Var.d;
        Boolean bool2 = this.d;
        if (bool2 == null) {
            if (bool != null) {
                return false;
            }
        } else if (!bool2.equals(bool)) {
            return false;
        }
        v13 v13Var = da0Var.e;
        v13 v13Var2 = this.e;
        if (v13Var2 == null) {
            if (v13Var != null) {
                return false;
            }
        } else if (!v13Var2.equals(v13Var)) {
            return false;
        }
        List list5 = da0Var.f;
        List list6 = this.f;
        if (list6 == null) {
            if (list5 != null) {
                return false;
            }
        } else if (!list6.equals(list5)) {
            return false;
        }
        return this.g == da0Var.g;
    }

    public final int hashCode() {
        int hashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        List list = this.b;
        int hashCode2 = (hashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.c;
        int hashCode3 = (hashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.d;
        int hashCode4 = (hashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        v13 v13Var = this.e;
        int hashCode5 = (hashCode4 ^ (v13Var == null ? 0 : v13Var.hashCode())) * 1000003;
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
        return gp9.l(sb, this.g, "}");
    }
}
