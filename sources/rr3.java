// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class rr3 implements d29 {
    public static final Object c = new Object();
    public volatile d29 a;
    public volatile Object b;

    public static d29 a(d29 d29Var) {
        if (d29Var instanceof rr3) {
            return d29Var;
        }
        rr3 rr3Var = new rr3();
        rr3Var.b = c;
        rr3Var.a = d29Var;
        return rr3Var;
    }

    @Override // d29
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
