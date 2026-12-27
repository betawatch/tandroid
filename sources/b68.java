// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class b68 {
    public final Object a;
    public int b;
    public final /* synthetic */ c68 c;

    public b68(c68 c68Var, int i) {
        this.c = c68Var;
        this.a = c68Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        c68 c68Var = this.c;
        if (i == -1 || i >= c68Var.c || !l1h.a(obj, c68Var.a[i])) {
            this.b = c68Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return c68Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b68) {
            b68 b68Var = (b68) obj;
            if (a() == b68Var.a() && l1h.a(this.a, b68Var.a)) {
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
