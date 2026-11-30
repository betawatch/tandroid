// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fa0 extends tn7 {
    public final sn7 a;
    public final rn7 b;

    public fa0(sn7 sn7Var, rn7 rn7Var) {
        this.a = sn7Var;
        this.b = rn7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof tn7) {
            tn7 tn7Var = (tn7) obj;
            sn7 sn7Var = this.a;
            if (sn7Var != null ? sn7Var.equals(((fa0) tn7Var).a) : ((fa0) tn7Var).a == null) {
                rn7 rn7Var = this.b;
                fa0 fa0Var = (fa0) tn7Var;
                if (rn7Var != null ? rn7Var.equals(fa0Var.b) : fa0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        sn7 sn7Var = this.a;
        int hashCode = ((sn7Var == null ? 0 : sn7Var.hashCode()) ^ 1000003) * 1000003;
        rn7 rn7Var = this.b;
        return hashCode ^ (rn7Var != null ? rn7Var.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
