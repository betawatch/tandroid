// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class aq3 implements az8 {
    public static final Object c = new Object();
    public volatile az8 a;
    public volatile Object b;

    public static az8 a(az8 az8Var) {
        if (az8Var instanceof aq3) {
            return az8Var;
        }
        aq3 aq3Var = new aq3();
        aq3Var.b = c;
        aq3Var.a = az8Var;
        return aq3Var;
    }

    @Override // az8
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
