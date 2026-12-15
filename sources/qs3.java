// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class qs3 implements a69 {
    public static final Object c = new Object();
    public volatile a69 a;
    public volatile Object b;

    public static a69 a(a69 a69Var) {
        if (a69Var instanceof qs3) {
            return a69Var;
        }
        qs3 qs3Var = new qs3();
        qs3Var.b = c;
        qs3Var.a = a69Var;
        return qs3Var;
    }

    @Override // a69
    public final Object get() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.b;
            if (obj == obj3) {
                obj = this.a.get();
                Object obj4 = this.b;
                if (obj4 != obj3 && obj4 != obj) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                }
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }
}
