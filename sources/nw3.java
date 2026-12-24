// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nw3 implements me9 {
    public static final Object c = new Object();
    public volatile me9 a;
    public volatile Object b;

    public static me9 a(me9 me9Var) {
        if (me9Var instanceof nw3) {
            return me9Var;
        }
        nw3 nw3Var = new nw3();
        nw3Var.b = c;
        nw3Var.a = me9Var;
        return nw3Var;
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
