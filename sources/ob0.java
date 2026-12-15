// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ob0 extends xr7 {
    public final wr7 a;
    public final vr7 b;

    public ob0(wr7 wr7Var, vr7 vr7Var) {
        this.a = wr7Var;
        this.b = vr7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xr7) {
            xr7 xr7Var = (xr7) obj;
            wr7 wr7Var = this.a;
            if (wr7Var != null ? wr7Var.equals(((ob0) xr7Var).a) : ((ob0) xr7Var).a == null) {
                vr7 vr7Var = this.b;
                ob0 ob0Var = (ob0) xr7Var;
                if (vr7Var != null ? vr7Var.equals(ob0Var.b) : ob0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        wr7 wr7Var = this.a;
        int hashCode = ((wr7Var == null ? 0 : wr7Var.hashCode()) ^ 1000003) * 1000003;
        vr7 vr7Var = this.b;
        return hashCode ^ (vr7Var != null ? vr7Var.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
