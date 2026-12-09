// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class bs3 implements f59 {
    public static final Object c = new Object();
    public volatile f59 a;
    public volatile Object b;

    public static f59 a(f59 f59Var) {
        if (f59Var instanceof bs3) {
            return f59Var;
        }
        bs3 bs3Var = new bs3();
        bs3Var.b = c;
        bs3Var.a = f59Var;
        return bs3Var;
    }

    @Override // f59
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
