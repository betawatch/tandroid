// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class n83 {
    public final m99 a;
    public final boolean b;

    public n83(m99 m99Var, boolean z) {
        this.a = m99Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n83) {
            n83 n83Var = (n83) obj;
            if (n83Var.a.equals(this.a) && n83Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.b).hashCode();
    }
}
