// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
