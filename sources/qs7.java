// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qs7 {
    public final Object a;
    public int b;
    public final /* synthetic */ rs7 c;

    public qs7(rs7 rs7Var, int i) {
        this.c = rs7Var;
        this.a = rs7Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        rs7 rs7Var = this.c;
        if (i == -1 || i >= rs7Var.c || !sxe.a(obj, rs7Var.a[i])) {
            this.b = rs7Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return rs7Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qs7) {
            qs7 qs7Var = (qs7) obj;
            if (a() == qs7Var.a() && sxe.a(this.a, qs7Var.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.a;
        return (obj == null ? 0 : obj.hashCode()) ^ a();
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        int a = a();
        if (a == 1) {
            return valueOf;
        }
        return valueOf + " x " + a;
    }
}
