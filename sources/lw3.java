// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class lw3 implements nd9 {
    public static final Object c = new Object();
    public volatile nd9 a;
    public volatile Object b;

    public static nd9 a(nd9 nd9Var) {
        if (nd9Var instanceof lw3) {
            return nd9Var;
        }
        lw3 lw3Var = new lw3();
        lw3Var.b = c;
        lw3Var.a = nd9Var;
        return lw3Var;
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
