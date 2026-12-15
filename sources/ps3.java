// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ps3 implements z59 {
    public static final Object c = new Object();
    public volatile z59 a;
    public volatile Object b;

    public static z59 a(z59 z59Var) {
        if (z59Var instanceof ps3) {
            return z59Var;
        }
        ps3 ps3Var = new ps3();
        ps3Var.b = c;
        ps3Var.a = z59Var;
        return ps3Var;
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
