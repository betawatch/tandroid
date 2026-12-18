// default package

import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qa0 extends l33 {
    public final List a;
    public final sa0 b;
    public final x23 c;
    public final c33 d;
    public final ta0 e;
    public final List f;

    public qa0(List list, sa0 sa0Var, x23 x23Var, c33 c33Var, ta0 ta0Var, List list2) {
        this.a = list;
        this.b = sa0Var;
        this.c = x23Var;
        this.d = c33Var;
        this.e = ta0Var;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l33)) {
            return false;
        }
        l33 l33Var = (l33) obj;
        List list = this.a;
        if (list == null) {
            if (((qa0) l33Var).a != null) {
                return false;
            }
        } else if (!list.equals(((qa0) l33Var).a)) {
            return false;
        }
        sa0 sa0Var = this.b;
        if (sa0Var == null) {
            if (((qa0) l33Var).b != null) {
                return false;
            }
        } else if (!sa0Var.equals(((qa0) l33Var).b)) {
            return false;
        }
        x23 x23Var = this.c;
        if (x23Var == null) {
            if (((qa0) l33Var).c != null) {
                return false;
            }
        } else if (!x23Var.equals(((qa0) l33Var).c)) {
            return false;
        }
        c33 c33Var = this.d;
        if (c33Var == null) {
            if (((qa0) l33Var).d != null) {
                return false;
            }
        } else if (!c33Var.equals(((qa0) l33Var).d)) {
            return false;
        }
        qa0 qa0Var = (qa0) l33Var;
        return this.e.equals(qa0Var.e) && this.f.equals(qa0Var.f);
    }

    public final int hashCode() {
        List list = this.a;
        int hashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        sa0 sa0Var = this.b;
        int hashCode2 = (hashCode ^ (sa0Var == null ? 0 : sa0Var.hashCode())) * 1000003;
        x23 x23Var = this.c;
        int hashCode3 = (hashCode2 ^ (x23Var == null ? 0 : x23Var.hashCode())) * 1000003;
        c33 c33Var = this.d;
        return ((((hashCode3 ^ (c33Var != null ? c33Var.hashCode() : 0)) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", profilingManagerInfo=" + this.d + ", signal=" + this.e + ", binaries=" + this.f + "}";
    }
}
