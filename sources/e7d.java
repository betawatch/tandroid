// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class e7d implements i7d {
    public static final Object c = new Object();
    public volatile f7d a;
    public volatile Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public static e7d b(f7d f7dVar) {
        if (f7dVar instanceof e7d) {
            return (e7d) f7dVar;
        }
        e7d e7dVar = new e7d();
        e7dVar.b = c;
        e7dVar.a = f7dVar;
        return e7dVar;
    }

    @Override // j7d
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
