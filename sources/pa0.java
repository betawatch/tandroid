// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class pa0 extends to7 {
    public final so7 a;
    public final ro7 b;

    public pa0(so7 so7Var, ro7 ro7Var) {
        this.a = so7Var;
        this.b = ro7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof to7) {
            to7 to7Var = (to7) obj;
            so7 so7Var = this.a;
            if (so7Var != null ? so7Var.equals(((pa0) to7Var).a) : ((pa0) to7Var).a == null) {
                ro7 ro7Var = this.b;
                pa0 pa0Var = (pa0) to7Var;
                if (ro7Var != null ? ro7Var.equals(pa0Var.b) : pa0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        so7 so7Var = this.a;
        int hashCode = ((so7Var == null ? 0 : so7Var.hashCode()) ^ 1000003) * 1000003;
        ro7 ro7Var = this.b;
        return hashCode ^ (ro7Var != null ? ro7Var.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
