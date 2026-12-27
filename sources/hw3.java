// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hw3 implements je9 {
    public static final Object c = new Object();
    public volatile je9 a;
    public volatile Object b;

    public static je9 a(je9 je9Var) {
        if (je9Var instanceof hw3) {
            return je9Var;
        }
        hw3 hw3Var = new hw3();
        hw3Var.b = c;
        hw3Var.a = je9Var;
        return hw3Var;
    }

    @Override // je9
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
