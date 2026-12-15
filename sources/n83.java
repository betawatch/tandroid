// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class n83 {
    public final j99 a;
    public final boolean b;

    public n83(j99 j99Var, boolean z) {
        this.a = j99Var;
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
