// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class fdd implements jdd {
    public static final Object c = new Object();
    public volatile gdd a;
    public volatile Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public static fdd b(gdd gddVar) {
        if (gddVar instanceof fdd) {
            return (fdd) gddVar;
        }
        fdd fddVar = new fdd();
        fddVar.b = c;
        fddVar.a = gddVar;
        return fddVar;
    }

    @Override // kdd
    public final Object a() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.b;
            if (obj == obj3) {
                obj = this.a.a();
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
