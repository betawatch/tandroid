// default package

import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ea0 extends u13 {
    public final List a;
    public final ga0 b;
    public final g13 c;
    public final l13 d;
    public final ha0 e;
    public final List f;

    public ea0(List list, ga0 ga0Var, g13 g13Var, l13 l13Var, ha0 ha0Var, List list2) {
        this.a = list;
        this.b = ga0Var;
        this.c = g13Var;
        this.d = l13Var;
        this.e = ha0Var;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u13)) {
            return false;
        }
        u13 u13Var = (u13) obj;
        List list = this.a;
        if (list == null) {
            if (((ea0) u13Var).a != null) {
                return false;
            }
        } else if (!list.equals(((ea0) u13Var).a)) {
            return false;
        }
        ga0 ga0Var = this.b;
        if (ga0Var == null) {
            if (((ea0) u13Var).b != null) {
                return false;
            }
        } else if (!ga0Var.equals(((ea0) u13Var).b)) {
            return false;
        }
        g13 g13Var = this.c;
        if (g13Var == null) {
            if (((ea0) u13Var).c != null) {
                return false;
            }
        } else if (!g13Var.equals(((ea0) u13Var).c)) {
            return false;
        }
        l13 l13Var = this.d;
        if (l13Var == null) {
            if (((ea0) u13Var).d != null) {
                return false;
            }
        } else if (!l13Var.equals(((ea0) u13Var).d)) {
            return false;
        }
        ea0 ea0Var = (ea0) u13Var;
        return this.e.equals(ea0Var.e) && this.f.equals(ea0Var.f);
    }

    public final int hashCode() {
        List list = this.a;
        int hashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        ga0 ga0Var = this.b;
        int hashCode2 = (hashCode ^ (ga0Var == null ? 0 : ga0Var.hashCode())) * 1000003;
        g13 g13Var = this.c;
        int hashCode3 = (hashCode2 ^ (g13Var == null ? 0 : g13Var.hashCode())) * 1000003;
        l13 l13Var = this.d;
        return ((((hashCode3 ^ (l13Var != null ? l13Var.hashCode() : 0)) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", profilingManagerInfo=" + this.d + ", signal=" + this.e + ", binaries=" + this.f + "}";
    }
}
