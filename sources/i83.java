// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class i83 {
    public final kb9 a;
    public final boolean b;

    public i83(kb9 kb9Var, boolean z) {
        this.a = kb9Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i83) {
            i83 i83Var = (i83) obj;
            if (i83Var.a.equals(this.a) && i83Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.b).hashCode();
    }
}
