// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class by7 {
    public final Object a;
    public int b;
    public final /* synthetic */ cy7 c;

    public by7(cy7 cy7Var, int i) {
        this.c = cy7Var;
        this.a = cy7Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        cy7 cy7Var = this.c;
        if (i == -1 || i >= cy7Var.c || !z3f.a(obj, cy7Var.a[i])) {
            this.b = cy7Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return cy7Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof by7) {
            by7 by7Var = (by7) obj;
            if (a() == by7Var.a() && z3f.a(this.a, by7Var.a)) {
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
