// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class b30 {
    public static final b30 d = new a30().a();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public b30(a30 a30Var) {
        this.a = a30Var.a;
        this.b = a30Var.b;
        this.c = a30Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b30.class != obj.getClass()) {
            return false;
        }
        b30 b30Var = (b30) obj;
        return this.a == b30Var.a && this.b == b30Var.b && this.c == b30Var.c;
    }

    public final int hashCode() {
        return ((this.a ? 1 : 0) << 2) + ((this.b ? 1 : 0) << 1) + (this.c ? 1 : 0);
    }
}
