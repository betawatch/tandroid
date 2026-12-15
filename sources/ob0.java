// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ob0 extends vr7 {
    public final ur7 a;
    public final tr7 b;

    public ob0(ur7 ur7Var, tr7 tr7Var) {
        this.a = ur7Var;
        this.b = tr7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof vr7) {
            vr7 vr7Var = (vr7) obj;
            ur7 ur7Var = this.a;
            if (ur7Var != null ? ur7Var.equals(((ob0) vr7Var).a) : ((ob0) vr7Var).a == null) {
                tr7 tr7Var = this.b;
                ob0 ob0Var = (ob0) vr7Var;
                if (tr7Var != null ? tr7Var.equals(ob0Var.b) : ob0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        ur7 ur7Var = this.a;
        int hashCode = ((ur7Var == null ? 0 : ur7Var.hashCode()) ^ 1000003) * 1000003;
        tr7 tr7Var = this.b;
        return hashCode ^ (tr7Var != null ? tr7Var.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
