// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class as3 implements e59 {
    public static final Object c = new Object();
    public volatile e59 a;
    public volatile Object b;

    public static e59 a(e59 e59Var) {
        if (e59Var instanceof as3) {
            return e59Var;
        }
        as3 as3Var = new as3();
        as3Var.b = c;
        as3Var.a = e59Var;
        return as3Var;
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
