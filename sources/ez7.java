// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ez7 {
    public final Object a;
    public int b;
    public final /* synthetic */ fz7 c;

    public ez7(fz7 fz7Var, int i) {
        this.c = fz7Var;
        this.a = fz7Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        fz7 fz7Var = this.c;
        if (i == -1 || i >= fz7Var.c || !k6f.a(obj, fz7Var.a[i])) {
            this.b = fz7Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return fz7Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ez7) {
            ez7 ez7Var = (ez7) obj;
            if (a() == ez7Var.a() && k6f.a(this.a, ez7Var.a)) {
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
