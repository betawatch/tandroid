// default package

import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ea0 extends w13 {
    public final List a;
    public final ga0 b;
    public final i13 c;
    public final n13 d;
    public final ha0 e;
    public final List f;

    public ea0(List list, ga0 ga0Var, i13 i13Var, n13 n13Var, ha0 ha0Var, List list2) {
        this.a = list;
        this.b = ga0Var;
        this.c = i13Var;
        this.d = n13Var;
        this.e = ha0Var;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w13)) {
            return false;
        }
        w13 w13Var = (w13) obj;
        List list = this.a;
        if (list == null) {
            if (((ea0) w13Var).a != null) {
                return false;
            }
        } else if (!list.equals(((ea0) w13Var).a)) {
            return false;
        }
        ga0 ga0Var = this.b;
        if (ga0Var == null) {
            if (((ea0) w13Var).b != null) {
                return false;
            }
        } else if (!ga0Var.equals(((ea0) w13Var).b)) {
            return false;
        }
        i13 i13Var = this.c;
        if (i13Var == null) {
            if (((ea0) w13Var).c != null) {
                return false;
            }
        } else if (!i13Var.equals(((ea0) w13Var).c)) {
            return false;
        }
        n13 n13Var = this.d;
        if (n13Var == null) {
            if (((ea0) w13Var).d != null) {
                return false;
            }
        } else if (!n13Var.equals(((ea0) w13Var).d)) {
            return false;
        }
        ea0 ea0Var = (ea0) w13Var;
        return this.e.equals(ea0Var.e) && this.f.equals(ea0Var.f);
    }

    public final int hashCode() {
        List list = this.a;
        int hashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        ga0 ga0Var = this.b;
        int hashCode2 = (hashCode ^ (ga0Var == null ? 0 : ga0Var.hashCode())) * 1000003;
        i13 i13Var = this.c;
        int hashCode3 = (hashCode2 ^ (i13Var == null ? 0 : i13Var.hashCode())) * 1000003;
        n13 n13Var = this.d;
        return ((((hashCode3 ^ (n13Var != null ? n13Var.hashCode() : 0)) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", profilingManagerInfo=" + this.d + ", signal=" + this.e + ", binaries=" + this.f + "}";
    }
}
