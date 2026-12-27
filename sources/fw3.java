// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fw3 implements id9 {
    public static final Object c = new Object();
    public volatile id9 a;
    public volatile Object b;

    public static id9 a(id9 id9Var) {
        if (id9Var instanceof fw3) {
            return id9Var;
        }
        fw3 fw3Var = new fw3();
        fw3Var.b = c;
        fw3Var.a = id9Var;
        return fw3Var;
    }

    @Override // jd9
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
