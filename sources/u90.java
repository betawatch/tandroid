// default package

import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class u90 extends n13 {
    public final List a;
    public final w90 b;
    public final z03 c;
    public final e13 d;
    public final x90 e;
    public final List f;

    public u90(List list, w90 w90Var, z03 z03Var, e13 e13Var, x90 x90Var, List list2) {
        this.a = list;
        this.b = w90Var;
        this.c = z03Var;
        this.d = e13Var;
        this.e = x90Var;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n13)) {
            return false;
        }
        n13 n13Var = (n13) obj;
        List list = this.a;
        if (list == null) {
            if (((u90) n13Var).a != null) {
                return false;
            }
        } else if (!list.equals(((u90) n13Var).a)) {
            return false;
        }
        w90 w90Var = this.b;
        if (w90Var == null) {
            if (((u90) n13Var).b != null) {
                return false;
            }
        } else if (!w90Var.equals(((u90) n13Var).b)) {
            return false;
        }
        z03 z03Var = this.c;
        if (z03Var == null) {
            if (((u90) n13Var).c != null) {
                return false;
            }
        } else if (!z03Var.equals(((u90) n13Var).c)) {
            return false;
        }
        e13 e13Var = this.d;
        if (e13Var == null) {
            if (((u90) n13Var).d != null) {
                return false;
            }
        } else if (!e13Var.equals(((u90) n13Var).d)) {
            return false;
        }
        u90 u90Var = (u90) n13Var;
        return this.e.equals(u90Var.e) && this.f.equals(u90Var.f);
    }

    public final int hashCode() {
        List list = this.a;
        int hashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        w90 w90Var = this.b;
        int hashCode2 = (hashCode ^ (w90Var == null ? 0 : w90Var.hashCode())) * 1000003;
        z03 z03Var = this.c;
        int hashCode3 = (hashCode2 ^ (z03Var == null ? 0 : z03Var.hashCode())) * 1000003;
        e13 e13Var = this.d;
        return ((((hashCode3 ^ (e13Var != null ? e13Var.hashCode() : 0)) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", profilingManagerInfo=" + this.d + ", signal=" + this.e + ", binaries=" + this.f + "}";
    }
}
