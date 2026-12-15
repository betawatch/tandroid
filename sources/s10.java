// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class s10 {
    public static final s10 d = new r10().a();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public s10(r10 r10Var) {
        this.a = r10Var.a;
        this.b = r10Var.b;
        this.c = r10Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s10.class != obj.getClass()) {
            return false;
        }
        s10 s10Var = (s10) obj;
        return this.a == s10Var.a && this.b == s10Var.b && this.c == s10Var.c;
    }

    public final int hashCode() {
        return ((this.a ? 1 : 0) << 2) + ((this.b ? 1 : 0) << 1) + (this.c ? 1 : 0);
    }
}
