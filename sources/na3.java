// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class na3 {
    public final zg9 a;
    public final boolean b;

    public na3(zg9 zg9Var, boolean z) {
        this.a = zg9Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof na3) {
            na3 na3Var = (na3) obj;
            if (na3Var.a.equals(this.a) && na3Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.b).hashCode();
    }
}
