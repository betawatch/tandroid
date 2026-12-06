// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ib0 extends aq7 {
    public final zp7 a;
    public final yp7 b;

    public ib0(zp7 zp7Var, yp7 yp7Var) {
        this.a = zp7Var;
        this.b = yp7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof aq7) {
            aq7 aq7Var = (aq7) obj;
            zp7 zp7Var = this.a;
            if (zp7Var != null ? zp7Var.equals(((ib0) aq7Var).a) : ((ib0) aq7Var).a == null) {
                yp7 yp7Var = this.b;
                ib0 ib0Var = (ib0) aq7Var;
                if (yp7Var != null ? yp7Var.equals(ib0Var.b) : ib0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        zp7 zp7Var = this.a;
        int hashCode = ((zp7Var == null ? 0 : zp7Var.hashCode()) ^ 1000003) * 1000003;
        yp7 yp7Var = this.b;
        return hashCode ^ (yp7Var != null ? yp7Var.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
