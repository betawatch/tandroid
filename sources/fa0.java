// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class fa0 extends rm7 {
    public final qm7 a;
    public final pm7 b;

    public fa0(qm7 qm7Var, pm7 pm7Var) {
        this.a = qm7Var;
        this.b = pm7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof rm7) {
            rm7 rm7Var = (rm7) obj;
            qm7 qm7Var = this.a;
            if (qm7Var != null ? qm7Var.equals(((fa0) rm7Var).a) : ((fa0) rm7Var).a == null) {
                pm7 pm7Var = this.b;
                fa0 fa0Var = (fa0) rm7Var;
                if (pm7Var != null ? pm7Var.equals(fa0Var.b) : fa0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        qm7 qm7Var = this.a;
        int hashCode = ((qm7Var == null ? 0 : qm7Var.hashCode()) ^ 1000003) * 1000003;
        pm7 pm7Var = this.b;
        return hashCode ^ (pm7Var != null ? pm7Var.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
