// default package

import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ob0 extends f43 {
    public final List a;
    public final qb0 b;
    public final r33 c;
    public final w33 d;
    public final rb0 e;
    public final List f;

    public ob0(List list, qb0 qb0Var, r33 r33Var, w33 w33Var, rb0 rb0Var, List list2) {
        this.a = list;
        this.b = qb0Var;
        this.c = r33Var;
        this.d = w33Var;
        this.e = rb0Var;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f43)) {
            return false;
        }
        f43 f43Var = (f43) obj;
        List list = this.a;
        if (list == null) {
            if (((ob0) f43Var).a != null) {
                return false;
            }
        } else if (!list.equals(((ob0) f43Var).a)) {
            return false;
        }
        qb0 qb0Var = this.b;
        if (qb0Var == null) {
            if (((ob0) f43Var).b != null) {
                return false;
            }
        } else if (!qb0Var.equals(((ob0) f43Var).b)) {
            return false;
        }
        r33 r33Var = this.c;
        if (r33Var == null) {
            if (((ob0) f43Var).c != null) {
                return false;
            }
        } else if (!r33Var.equals(((ob0) f43Var).c)) {
            return false;
        }
        w33 w33Var = this.d;
        if (w33Var == null) {
            if (((ob0) f43Var).d != null) {
                return false;
            }
        } else if (!w33Var.equals(((ob0) f43Var).d)) {
            return false;
        }
        ob0 ob0Var = (ob0) f43Var;
        return this.e.equals(ob0Var.e) && this.f.equals(ob0Var.f);
    }

    public final int hashCode() {
        List list = this.a;
        int hashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        qb0 qb0Var = this.b;
        int hashCode2 = (hashCode ^ (qb0Var == null ? 0 : qb0Var.hashCode())) * 1000003;
        r33 r33Var = this.c;
        int hashCode3 = (hashCode2 ^ (r33Var == null ? 0 : r33Var.hashCode())) * 1000003;
        w33 w33Var = this.d;
        return ((((hashCode3 ^ (w33Var != null ? w33Var.hashCode() : 0)) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", profilingManagerInfo=" + this.d + ", signal=" + this.e + ", binaries=" + this.f + "}";
    }
}
