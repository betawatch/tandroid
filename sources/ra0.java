// default package

import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ra0 extends zy2 {
    public final sa0 a;
    public final List b;
    public final List c;
    public final Boolean d;
    public final yy2 e;
    public final List f;
    public final int g;

    public ra0(sa0 sa0Var, List list, List list2, Boolean bool, yy2 yy2Var, List list3, int i) {
        this.a = sa0Var;
        this.b = list;
        this.c = list2;
        this.d = bool;
        this.e = yy2Var;
        this.f = list3;
        this.g = i;
    }

    public final qa0 a() {
        qa0 qa0Var = new qa0();
        qa0Var.a = this.a;
        qa0Var.b = this.b;
        qa0Var.c = this.c;
        qa0Var.d = this.d;
        qa0Var.e = this.e;
        qa0Var.f = this.f;
        qa0Var.g = this.g;
        qa0Var.h = (byte) 1;
        return qa0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zy2)) {
            return false;
        }
        ra0 ra0Var = (ra0) ((zy2) obj);
        if (!this.a.equals(ra0Var.a)) {
            return false;
        }
        List list = ra0Var.b;
        List list2 = this.b;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else if (!list2.equals(list)) {
            return false;
        }
        List list3 = ra0Var.c;
        List list4 = this.c;
        if (list4 == null) {
            if (list3 != null) {
                return false;
            }
        } else if (!list4.equals(list3)) {
            return false;
        }
        Boolean bool = ra0Var.d;
        Boolean bool2 = this.d;
        if (bool2 == null) {
            if (bool != null) {
                return false;
            }
        } else if (!bool2.equals(bool)) {
            return false;
        }
        yy2 yy2Var = ra0Var.e;
        yy2 yy2Var2 = this.e;
        if (yy2Var2 == null) {
            if (yy2Var != null) {
                return false;
            }
        } else if (!yy2Var2.equals(yy2Var)) {
            return false;
        }
        List list5 = ra0Var.f;
        List list6 = this.f;
        if (list6 == null) {
            if (list5 != null) {
                return false;
            }
        } else if (!list6.equals(list5)) {
            return false;
        }
        return this.g == ra0Var.g;
    }

    public final int hashCode() {
        int hashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        List list = this.b;
        int hashCode2 = (hashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.c;
        int hashCode3 = (hashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.d;
        int hashCode4 = (hashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        yy2 yy2Var = this.e;
        int hashCode5 = (hashCode4 ^ (yy2Var == null ? 0 : yy2Var.hashCode())) * 1000003;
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
        return dja.k(sb, this.g, "}");
    }
}
