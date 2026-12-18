// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class fv3 implements tc9 {
    public static final Object c = new Object();
    public volatile tc9 a;
    public volatile Object b;

    public static tc9 a(tc9 tc9Var) {
        if (tc9Var instanceof fv3) {
            return tc9Var;
        }
        fv3 fv3Var = new fv3();
        fv3Var.b = c;
        fv3Var.a = tc9Var;
        return fv3Var;
    }

    @Override // uc9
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
