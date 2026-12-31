// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class pr3 implements v19 {
    public static final Object c = new Object();
    public volatile v19 a;
    public volatile Object b;

    public static v19 a(v19 v19Var) {
        if (v19Var instanceof pr3) {
            return v19Var;
        }
        pr3 pr3Var = new pr3();
        pr3Var.b = c;
        pr3Var.a = v19Var;
        return pr3Var;
    }

    @Override // w19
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
