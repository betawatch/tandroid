// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class sv7 {
    public final Object a;
    public int b;
    public final /* synthetic */ tv7 c;

    public sv7(tv7 tv7Var, int i) {
        this.c = tv7Var;
        this.a = tv7Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        tv7 tv7Var = this.c;
        if (i == -1 || i >= tv7Var.c || !n1f.a(obj, tv7Var.a[i])) {
            this.b = tv7Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return tv7Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sv7) {
            sv7 sv7Var = (sv7) obj;
            if (a() == sv7Var.a() && n1f.a(this.a, sv7Var.a)) {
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
