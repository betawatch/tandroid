// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class t73 {
    public final sa9 a;
    public final boolean b;

    public t73(sa9 sa9Var, boolean z) {
        this.a = sa9Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t73) {
            t73 t73Var = (t73) obj;
            if (t73Var.a.equals(this.a) && t73Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.b).hashCode();
    }
}
