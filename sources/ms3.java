// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ms3 implements v59 {
    public static final Object c = new Object();
    public volatile v59 a;
    public volatile Object b;

    public static v59 a(v59 v59Var) {
        if (v59Var instanceof ms3) {
            return v59Var;
        }
        ms3 ms3Var = new ms3();
        ms3Var.b = c;
        ms3Var.a = v59Var;
        return ms3Var;
    }

    @Override // w59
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
