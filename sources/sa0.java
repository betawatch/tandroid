// default package

import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class sa0 extends zz2 {
    public final ta0 a;
    public final List b;
    public final List c;
    public final Boolean d;
    public final yz2 e;
    public final List f;
    public final int g;

    public sa0(ta0 ta0Var, List list, List list2, Boolean bool, yz2 yz2Var, List list3, int i) {
        this.a = ta0Var;
        this.b = list;
        this.c = list2;
        this.d = bool;
        this.e = yz2Var;
        this.f = list3;
        this.g = i;
    }

    public final ra0 a() {
        ra0 ra0Var = new ra0();
        ra0Var.a = this.a;
        ra0Var.b = this.b;
        ra0Var.c = this.c;
        ra0Var.d = this.d;
        ra0Var.e = this.e;
        ra0Var.f = this.f;
        ra0Var.g = this.g;
        ra0Var.h = (byte) 1;
        return ra0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zz2)) {
            return false;
        }
        sa0 sa0Var = (sa0) ((zz2) obj);
        if (!this.a.equals(sa0Var.a)) {
            return false;
        }
        List list = sa0Var.b;
        List list2 = this.b;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else if (!list2.equals(list)) {
            return false;
        }
        List list3 = sa0Var.c;
        List list4 = this.c;
        if (list4 == null) {
            if (list3 != null) {
                return false;
            }
        } else if (!list4.equals(list3)) {
            return false;
        }
        Boolean bool = sa0Var.d;
        Boolean bool2 = this.d;
        if (bool2 == null) {
            if (bool != null) {
                return false;
            }
        } else if (!bool2.equals(bool)) {
            return false;
        }
        yz2 yz2Var = sa0Var.e;
        yz2 yz2Var2 = this.e;
        if (yz2Var2 == null) {
            if (yz2Var != null) {
                return false;
            }
        } else if (!yz2Var2.equals(yz2Var)) {
            return false;
        }
        List list5 = sa0Var.f;
        List list6 = this.f;
        if (list6 == null) {
            if (list5 != null) {
                return false;
            }
        } else if (!list6.equals(list5)) {
            return false;
        }
        return this.g == sa0Var.g;
    }

    public final int hashCode() {
        int hashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        List list = this.b;
        int hashCode2 = (hashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.c;
        int hashCode3 = (hashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.d;
        int hashCode4 = (hashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        yz2 yz2Var = this.e;
        int hashCode5 = (hashCode4 ^ (yz2Var == null ? 0 : yz2Var.hashCode())) * 1000003;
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
        return loa.l(sb, this.g, "}");
    }
}
