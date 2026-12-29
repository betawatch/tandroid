// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class gt3 implements e79 {
    public static final Object c = new Object();
    public volatile e79 a;
    public volatile Object b;

    public static e79 a(e79 e79Var) {
        if (e79Var instanceof gt3) {
            return e79Var;
        }
        gt3 gt3Var = new gt3();
        gt3Var.b = c;
        gt3Var.a = e79Var;
        return gt3Var;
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
