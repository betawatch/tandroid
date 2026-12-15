// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ps3 implements b69 {
    public static final Object c = new Object();
    public volatile b69 a;
    public volatile Object b;

    public static b69 a(b69 b69Var) {
        if (b69Var instanceof ps3) {
            return b69Var;
        }
        ps3 ps3Var = new ps3();
        ps3Var.b = c;
        ps3Var.a = b69Var;
        return ps3Var;
    }

    @Override // c69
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
