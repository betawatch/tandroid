// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class dq3 implements j09 {
    public static final Object c = new Object();
    public volatile j09 a;
    public volatile Object b;

    public static j09 a(j09 j09Var) {
        if (j09Var instanceof dq3) {
            return j09Var;
        }
        dq3 dq3Var = new dq3();
        dq3Var.b = c;
        dq3Var.a = j09Var;
        return dq3Var;
    }

    @Override // j09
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
