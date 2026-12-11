// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class nb0 extends vq7 {
    public final uq7 a;
    public final tq7 b;

    public nb0(uq7 uq7Var, tq7 tq7Var) {
        this.a = uq7Var;
        this.b = tq7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof vq7) {
            vq7 vq7Var = (vq7) obj;
            uq7 uq7Var = this.a;
            if (uq7Var != null ? uq7Var.equals(((nb0) vq7Var).a) : ((nb0) vq7Var).a == null) {
                tq7 tq7Var = this.b;
                nb0 nb0Var = (nb0) vq7Var;
                if (tq7Var != null ? tq7Var.equals(nb0Var.b) : nb0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        uq7 uq7Var = this.a;
        int hashCode = ((uq7Var == null ? 0 : uq7Var.hashCode()) ^ 1000003) * 1000003;
        tq7 tq7Var = this.b;
        return hashCode ^ (tq7Var != null ? tq7Var.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
