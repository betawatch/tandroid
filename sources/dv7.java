// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class dv7 {
    public final Object a;
    public int b;
    public final /* synthetic */ ev7 c;

    public dv7(ev7 ev7Var, int i) {
        this.c = ev7Var;
        this.a = ev7Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        ev7 ev7Var = this.c;
        if (i == -1 || i >= ev7Var.c || !q0f.a(obj, ev7Var.a[i])) {
            this.b = ev7Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return ev7Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dv7) {
            dv7 dv7Var = (dv7) obj;
            if (a() == dv7Var.a() && q0f.a(this.a, dv7Var.a)) {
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
