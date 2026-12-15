// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class cz7 {
    public final Object a;
    public int b;
    public final /* synthetic */ dz7 c;

    public cz7(dz7 dz7Var, int i) {
        this.c = dz7Var;
        this.a = dz7Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        dz7 dz7Var = this.c;
        if (i == -1 || i >= dz7Var.c || !i6f.a(obj, dz7Var.a[i])) {
            this.b = dz7Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return dz7Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cz7) {
            cz7 cz7Var = (cz7) obj;
            if (a() == cz7Var.a() && i6f.a(this.a, cz7Var.a)) {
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
