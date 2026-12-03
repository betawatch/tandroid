// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class qr3 implements c29 {
    public static final Object c = new Object();
    public volatile c29 a;
    public volatile Object b;

    public static c29 a(c29 c29Var) {
        if (c29Var instanceof qr3) {
            return c29Var;
        }
        qr3 qr3Var = new qr3();
        qr3Var.b = c;
        qr3Var.a = c29Var;
        return qr3Var;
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
