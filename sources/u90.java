// default package

import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class u90 extends m13 {
    public final List a;
    public final w90 b;
    public final y03 c;
    public final d13 d;
    public final x90 e;
    public final List f;

    public u90(List list, w90 w90Var, y03 y03Var, d13 d13Var, x90 x90Var, List list2) {
        this.a = list;
        this.b = w90Var;
        this.c = y03Var;
        this.d = d13Var;
        this.e = x90Var;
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
            if (((u90) m13Var).a != null) {
                return false;
            }
        } else if (!list.equals(((u90) m13Var).a)) {
            return false;
        }
        w90 w90Var = this.b;
        if (w90Var == null) {
            if (((u90) m13Var).b != null) {
                return false;
            }
        } else if (!w90Var.equals(((u90) m13Var).b)) {
            return false;
        }
        y03 y03Var = this.c;
        if (y03Var == null) {
            if (((u90) m13Var).c != null) {
                return false;
            }
        } else if (!y03Var.equals(((u90) m13Var).c)) {
            return false;
        }
        d13 d13Var = this.d;
        if (d13Var == null) {
            if (((u90) m13Var).d != null) {
                return false;
            }
        } else if (!d13Var.equals(((u90) m13Var).d)) {
            return false;
        }
        u90 u90Var = (u90) m13Var;
        return this.e.equals(u90Var.e) && this.f.equals(u90Var.f);
    }

    public final int hashCode() {
        List list = this.a;
        int hashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        w90 w90Var = this.b;
        int hashCode2 = (hashCode ^ (w90Var == null ? 0 : w90Var.hashCode())) * 1000003;
        y03 y03Var = this.c;
        int hashCode3 = (hashCode2 ^ (y03Var == null ? 0 : y03Var.hashCode())) * 1000003;
        d13 d13Var = this.d;
        return ((((hashCode3 ^ (d13Var != null ? d13Var.hashCode() : 0)) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", profilingManagerInfo=" + this.d + ", signal=" + this.e + ", binaries=" + this.f + "}";
    }
}
