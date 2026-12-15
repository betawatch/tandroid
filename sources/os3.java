// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class os3 implements y59 {
    public static final Object c = new Object();
    public volatile y59 a;
    public volatile Object b;

    public static y59 a(y59 y59Var) {
        if (y59Var instanceof os3) {
            return y59Var;
        }
        os3 os3Var = new os3();
        os3Var.b = c;
        os3Var.a = y59Var;
        return os3Var;
    }

    @Override // z59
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
