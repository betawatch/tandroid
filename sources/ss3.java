// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ss3 implements v79 {
    public static final Object c = new Object();
    public volatile v79 a;
    public volatile Object b;

    public static v79 a(v79 v79Var) {
        if (v79Var instanceof ss3) {
            return v79Var;
        }
        ss3 ss3Var = new ss3();
        ss3Var.b = c;
        ss3Var.a = v79Var;
        return ss3Var;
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
