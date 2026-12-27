// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gw3 implements jd9 {
    public static final Object c = new Object();
    public volatile jd9 a;
    public volatile Object b;

    public static jd9 a(jd9 jd9Var) {
        if (jd9Var instanceof gw3) {
            return jd9Var;
        }
        gw3 gw3Var = new gw3();
        gw3Var.b = c;
        gw3Var.a = jd9Var;
        return gw3Var;
    }

    @Override // jd9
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
