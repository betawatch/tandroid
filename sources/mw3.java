// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class mw3 implements le9 {
    public static final Object c = new Object();
    public volatile le9 a;
    public volatile Object b;

    public static le9 a(le9 le9Var) {
        if (le9Var instanceof mw3) {
            return le9Var;
        }
        mw3 mw3Var = new mw3();
        mw3Var.b = c;
        mw3Var.a = le9Var;
        return mw3Var;
    }

    @Override // me9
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
