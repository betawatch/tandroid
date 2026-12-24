// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ts3 implements w79 {
    public static final Object c = new Object();
    public volatile w79 a;
    public volatile Object b;

    public static w79 a(w79 w79Var) {
        if (w79Var instanceof ts3) {
            return w79Var;
        }
        ts3 ts3Var = new ts3();
        ts3Var.b = c;
        ts3Var.a = w79Var;
        return ts3Var;
    }

    @Override // w79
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
