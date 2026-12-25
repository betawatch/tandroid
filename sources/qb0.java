// default package

import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qb0 extends m43 {
    public final List a;
    public final sb0 b;
    public final y33 c;
    public final d43 d;
    public final tb0 e;
    public final List f;

    public qb0(List list, sb0 sb0Var, y33 y33Var, d43 d43Var, tb0 tb0Var, List list2) {
        this.a = list;
        this.b = sb0Var;
        this.c = y33Var;
        this.d = d43Var;
        this.e = tb0Var;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m43)) {
            return false;
        }
        m43 m43Var = (m43) obj;
        List list = this.a;
        if (list == null) {
            if (((qb0) m43Var).a != null) {
                return false;
            }
        } else if (!list.equals(((qb0) m43Var).a)) {
            return false;
        }
        sb0 sb0Var = this.b;
        if (sb0Var == null) {
            if (((qb0) m43Var).b != null) {
                return false;
            }
        } else if (!sb0Var.equals(((qb0) m43Var).b)) {
            return false;
        }
        y33 y33Var = this.c;
        if (y33Var == null) {
            if (((qb0) m43Var).c != null) {
                return false;
            }
        } else if (!y33Var.equals(((qb0) m43Var).c)) {
            return false;
        }
        d43 d43Var = this.d;
        if (d43Var == null) {
            if (((qb0) m43Var).d != null) {
                return false;
            }
        } else if (!d43Var.equals(((qb0) m43Var).d)) {
            return false;
        }
        qb0 qb0Var = (qb0) m43Var;
        return this.e.equals(qb0Var.e) && this.f.equals(qb0Var.f);
    }

    public final int hashCode() {
        List list = this.a;
        int hashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        sb0 sb0Var = this.b;
        int hashCode2 = (hashCode ^ (sb0Var == null ? 0 : sb0Var.hashCode())) * 1000003;
        y33 y33Var = this.c;
        int hashCode3 = (hashCode2 ^ (y33Var == null ? 0 : y33Var.hashCode())) * 1000003;
        d43 d43Var = this.d;
        return ((((hashCode3 ^ (d43Var != null ? d43Var.hashCode() : 0)) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", profilingManagerInfo=" + this.d + ", signal=" + this.e + ", binaries=" + this.f + "}";
    }
}
