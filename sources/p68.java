// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class p68 {
    public final Object a;
    public int b;
    public final /* synthetic */ q68 c;

    public p68(q68 q68Var, int i) {
        this.c = q68Var;
        this.a = q68Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        q68 q68Var = this.c;
        if (i == -1 || i >= q68Var.c || !z2h.a(obj, q68Var.a[i])) {
            this.b = q68Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return q68Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p68) {
            p68 p68Var = (p68) obj;
            if (a() == p68Var.a() && z2h.a(this.a, p68Var.a)) {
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
