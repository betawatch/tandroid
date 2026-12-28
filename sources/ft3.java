// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ft3 implements m59 {
    public static final Object c = new Object();
    public volatile m59 a;
    public volatile Object b;

    public static m59 a(m59 m59Var) {
        if (m59Var instanceof ft3) {
            return m59Var;
        }
        ft3 ft3Var = new ft3();
        ft3Var.b = c;
        ft3Var.a = m59Var;
        return ft3Var;
    }

    @Override // m59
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
