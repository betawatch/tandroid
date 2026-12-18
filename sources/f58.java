// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class f58 {
    public final Object a;
    public int b;
    public final /* synthetic */ g58 c;

    public f58(g58 g58Var, int i) {
        this.c = g58Var;
        this.a = g58Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        g58 g58Var = this.c;
        if (i == -1 || i >= g58Var.c || !chf.a(obj, g58Var.a[i])) {
            this.b = g58Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return g58Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f58) {
            f58 f58Var = (f58) obj;
            if (a() == f58Var.a() && chf.a(this.a, f58Var.a)) {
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
