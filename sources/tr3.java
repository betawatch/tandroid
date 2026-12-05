// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class tr3 implements l39 {
    public static final Object c = new Object();
    public volatile l39 a;
    public volatile Object b;

    public static l39 a(l39 l39Var) {
        if (l39Var instanceof tr3) {
            return l39Var;
        }
        tr3 tr3Var = new tr3();
        tr3Var.b = c;
        tr3Var.a = l39Var;
        return tr3Var;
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
