// default package

import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class t90 extends m13 {
    public final List a;
    public final v90 b;
    public final y03 c;
    public final d13 d;
    public final w90 e;
    public final List f;

    public t90(List list, v90 v90Var, y03 y03Var, d13 d13Var, w90 w90Var, List list2) {
        this.a = list;
        this.b = v90Var;
        this.c = y03Var;
        this.d = d13Var;
        this.e = w90Var;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m13)) {
            return false;
        }
        m13 m13Var = (m13) obj;
        List list = this.a;
        if (list == null) {
            if (((t90) m13Var).a != null) {
                return false;
            }
        } else if (!list.equals(((t90) m13Var).a)) {
            return false;
        }
        v90 v90Var = this.b;
        if (v90Var == null) {
            if (((t90) m13Var).b != null) {
                return false;
            }
        } else if (!v90Var.equals(((t90) m13Var).b)) {
            return false;
        }
        y03 y03Var = this.c;
        if (y03Var == null) {
            if (((t90) m13Var).c != null) {
                return false;
            }
        } else if (!y03Var.equals(((t90) m13Var).c)) {
            return false;
        }
        d13 d13Var = this.d;
        if (d13Var == null) {
            if (((t90) m13Var).d != null) {
                return false;
            }
        } else if (!d13Var.equals(((t90) m13Var).d)) {
            return false;
        }
        t90 t90Var = (t90) m13Var;
        return this.e.equals(t90Var.e) && this.f.equals(t90Var.f);
    }

    public final int hashCode() {
        List list = this.a;
        int hashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        v90 v90Var = this.b;
        int hashCode2 = (hashCode ^ (v90Var == null ? 0 : v90Var.hashCode())) * 1000003;
        y03 y03Var = this.c;
        int hashCode3 = (hashCode2 ^ (y03Var == null ? 0 : y03Var.hashCode())) * 1000003;
        d13 d13Var = this.d;
        return ((((hashCode3 ^ (d13Var != null ? d13Var.hashCode() : 0)) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", profilingManagerInfo=" + this.d + ", signal=" + this.e + ", binaries=" + this.f + "}";
    }
}
