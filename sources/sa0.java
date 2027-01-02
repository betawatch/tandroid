// default package

import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sa0 extends xy2 {
    public final List a;
    public final ua0 b;
    public final jy2 c;
    public final oy2 d;
    public final va0 e;
    public final List f;

    public sa0(List list, ua0 ua0Var, jy2 jy2Var, oy2 oy2Var, va0 va0Var, List list2) {
        this.a = list;
        this.b = ua0Var;
        this.c = jy2Var;
        this.d = oy2Var;
        this.e = va0Var;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xy2)) {
            return false;
        }
        xy2 xy2Var = (xy2) obj;
        List list = this.a;
        if (list == null) {
            if (((sa0) xy2Var).a != null) {
                return false;
            }
        } else if (!list.equals(((sa0) xy2Var).a)) {
            return false;
        }
        ua0 ua0Var = this.b;
        if (ua0Var == null) {
            if (((sa0) xy2Var).b != null) {
                return false;
            }
        } else if (!ua0Var.equals(((sa0) xy2Var).b)) {
            return false;
        }
        jy2 jy2Var = this.c;
        if (jy2Var == null) {
            if (((sa0) xy2Var).c != null) {
                return false;
            }
        } else if (!jy2Var.equals(((sa0) xy2Var).c)) {
            return false;
        }
        oy2 oy2Var = this.d;
        if (oy2Var == null) {
            if (((sa0) xy2Var).d != null) {
                return false;
            }
        } else if (!oy2Var.equals(((sa0) xy2Var).d)) {
            return false;
        }
        sa0 sa0Var = (sa0) xy2Var;
        return this.e.equals(sa0Var.e) && this.f.equals(sa0Var.f);
    }

    public final int hashCode() {
        List list = this.a;
        int hashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        ua0 ua0Var = this.b;
        int hashCode2 = (hashCode ^ (ua0Var == null ? 0 : ua0Var.hashCode())) * 1000003;
        jy2 jy2Var = this.c;
        int hashCode3 = (hashCode2 ^ (jy2Var == null ? 0 : jy2Var.hashCode())) * 1000003;
        oy2 oy2Var = this.d;
        return ((((hashCode3 ^ (oy2Var != null ? oy2Var.hashCode() : 0)) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", profilingManagerInfo=" + this.d + ", signal=" + this.e + ", binaries=" + this.f + "}";
    }
}
