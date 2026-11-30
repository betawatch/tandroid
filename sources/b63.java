// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class b63 {
    public final q29 a;
    public final boolean b;

    public b63(q29 q29Var, boolean z) {
        this.a = q29Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b63) {
            b63 b63Var = (b63) obj;
            if (b63Var.a.equals(this.a) && b63Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.b).hashCode();
    }
}
