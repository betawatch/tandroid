// default package

import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class fa0 extends e23 {
    public final List a;
    public final ha0 b;
    public final q13 c;
    public final v13 d;
    public final ia0 e;
    public final List f;

    public fa0(List list, ha0 ha0Var, q13 q13Var, v13 v13Var, ia0 ia0Var, List list2) {
        this.a = list;
        this.b = ha0Var;
        this.c = q13Var;
        this.d = v13Var;
        this.e = ia0Var;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e23)) {
            return false;
        }
        e23 e23Var = (e23) obj;
        List list = this.a;
        if (list == null) {
            if (((fa0) e23Var).a != null) {
                return false;
            }
        } else if (!list.equals(((fa0) e23Var).a)) {
            return false;
        }
        ha0 ha0Var = this.b;
        if (ha0Var == null) {
            if (((fa0) e23Var).b != null) {
                return false;
            }
        } else if (!ha0Var.equals(((fa0) e23Var).b)) {
            return false;
        }
        q13 q13Var = this.c;
        if (q13Var == null) {
            if (((fa0) e23Var).c != null) {
                return false;
            }
        } else if (!q13Var.equals(((fa0) e23Var).c)) {
            return false;
        }
        v13 v13Var = this.d;
        if (v13Var == null) {
            if (((fa0) e23Var).d != null) {
                return false;
            }
        } else if (!v13Var.equals(((fa0) e23Var).d)) {
            return false;
        }
        fa0 fa0Var = (fa0) e23Var;
        return this.e.equals(fa0Var.e) && this.f.equals(fa0Var.f);
    }

    public final int hashCode() {
        List list = this.a;
        int hashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        ha0 ha0Var = this.b;
        int hashCode2 = (hashCode ^ (ha0Var == null ? 0 : ha0Var.hashCode())) * 1000003;
        q13 q13Var = this.c;
        int hashCode3 = (hashCode2 ^ (q13Var == null ? 0 : q13Var.hashCode())) * 1000003;
        v13 v13Var = this.d;
        return ((((hashCode3 ^ (v13Var != null ? v13Var.hashCode() : 0)) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", profilingManagerInfo=" + this.d + ", signal=" + this.e + ", binaries=" + this.f + "}";
    }
}
