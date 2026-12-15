// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ns3 implements w59 {
    public static final Object c = new Object();
    public volatile w59 a;
    public volatile Object b;

    public static w59 a(w59 w59Var) {
        if (w59Var instanceof ns3) {
            return w59Var;
        }
        ns3 ns3Var = new ns3();
        ns3Var.b = c;
        ns3Var.a = w59Var;
        return ns3Var;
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
