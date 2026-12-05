// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class sr3 implements k39 {
    public static final Object c = new Object();
    public volatile k39 a;
    public volatile Object b;

    public static k39 a(k39 k39Var) {
        if (k39Var instanceof sr3) {
            return k39Var;
        }
        sr3 sr3Var = new sr3();
        sr3Var.b = c;
        sr3Var.a = k39Var;
        return sr3Var;
    }

    @Override // l39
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
