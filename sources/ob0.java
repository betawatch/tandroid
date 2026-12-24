// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ob0 extends zs7 {
    public final ys7 a;
    public final xs7 b;

    public ob0(ys7 ys7Var, xs7 xs7Var) {
        this.a = ys7Var;
        this.b = xs7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zs7) {
            zs7 zs7Var = (zs7) obj;
            ys7 ys7Var = this.a;
            if (ys7Var != null ? ys7Var.equals(((ob0) zs7Var).a) : ((ob0) zs7Var).a == null) {
                xs7 xs7Var = this.b;
                ob0 ob0Var = (ob0) zs7Var;
                if (xs7Var != null ? xs7Var.equals(ob0Var.b) : ob0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        ys7 ys7Var = this.a;
        int hashCode = ((ys7Var == null ? 0 : ys7Var.hashCode()) ^ 1000003) * 1000003;
        xs7 xs7Var = this.b;
        return hashCode ^ (xs7Var != null ? xs7Var.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
