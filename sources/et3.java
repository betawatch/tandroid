// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class et3 implements l59 {
    public static final Object c = new Object();
    public volatile l59 a;
    public volatile Object b;

    public static l59 a(l59 l59Var) {
        if (l59Var instanceof et3) {
            return l59Var;
        }
        et3 et3Var = new et3();
        et3Var.b = c;
        et3Var.a = l59Var;
        return et3Var;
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
