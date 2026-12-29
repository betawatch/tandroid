// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ft3 implements d79 {
    public static final Object c = new Object();
    public volatile d79 a;
    public volatile Object b;

    public static d79 a(d79 d79Var) {
        if (d79Var instanceof ft3) {
            return d79Var;
        }
        ft3 ft3Var = new ft3();
        ft3Var.b = c;
        ft3Var.a = d79Var;
        return ft3Var;
    }

    @Override // e79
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
