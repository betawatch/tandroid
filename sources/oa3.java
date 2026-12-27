// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class oa3 {
    public final yh9 a;
    public final boolean b;

    public oa3(yh9 yh9Var, boolean z) {
        this.a = yh9Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof oa3) {
            oa3 oa3Var = (oa3) obj;
            if (oa3Var.a.equals(this.a) && oa3Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.b).hashCode();
    }
}
