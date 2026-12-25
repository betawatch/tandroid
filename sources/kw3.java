// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class kw3 implements md9 {
    public static final Object c = new Object();
    public volatile md9 a;
    public volatile Object b;

    public static md9 a(md9 md9Var) {
        if (md9Var instanceof kw3) {
            return md9Var;
        }
        kw3 kw3Var = new kw3();
        kw3Var.b = c;
        kw3Var.a = md9Var;
        return kw3Var;
    }

    @Override // nd9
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
