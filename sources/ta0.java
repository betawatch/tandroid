// default package

import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ta0 extends xz2 {
    public final List a;
    public final va0 b;
    public final jz2 c;
    public final oz2 d;
    public final wa0 e;
    public final List f;

    public ta0(List list, va0 va0Var, jz2 jz2Var, oz2 oz2Var, wa0 wa0Var, List list2) {
        this.a = list;
        this.b = va0Var;
        this.c = jz2Var;
        this.d = oz2Var;
        this.e = wa0Var;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xz2)) {
            return false;
        }
        xz2 xz2Var = (xz2) obj;
        List list = this.a;
        if (list == null) {
            if (((ta0) xz2Var).a != null) {
                return false;
            }
        } else if (!list.equals(((ta0) xz2Var).a)) {
            return false;
        }
        va0 va0Var = this.b;
        if (va0Var == null) {
            if (((ta0) xz2Var).b != null) {
                return false;
            }
        } else if (!va0Var.equals(((ta0) xz2Var).b)) {
            return false;
        }
        jz2 jz2Var = this.c;
        if (jz2Var == null) {
            if (((ta0) xz2Var).c != null) {
                return false;
            }
        } else if (!jz2Var.equals(((ta0) xz2Var).c)) {
            return false;
        }
        oz2 oz2Var = this.d;
        if (oz2Var == null) {
            if (((ta0) xz2Var).d != null) {
                return false;
            }
        } else if (!oz2Var.equals(((ta0) xz2Var).d)) {
            return false;
        }
        ta0 ta0Var = (ta0) xz2Var;
        return this.e.equals(ta0Var.e) && this.f.equals(ta0Var.f);
    }

    public final int hashCode() {
        List list = this.a;
        int hashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        va0 va0Var = this.b;
        int hashCode2 = (hashCode ^ (va0Var == null ? 0 : va0Var.hashCode())) * 1000003;
        jz2 jz2Var = this.c;
        int hashCode3 = (hashCode2 ^ (jz2Var == null ? 0 : jz2Var.hashCode())) * 1000003;
        oz2 oz2Var = this.d;
        return ((((hashCode3 ^ (oz2Var != null ? oz2Var.hashCode() : 0)) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", profilingManagerInfo=" + this.d + ", signal=" + this.e + ", binaries=" + this.f + "}";
    }
}
