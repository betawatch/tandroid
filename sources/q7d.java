// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class q7d implements u7d {
    public static final Object c = new Object();
    public volatile r7d a;
    public volatile Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public static q7d b(r7d r7dVar) {
        if (r7dVar instanceof q7d) {
            return (q7d) r7dVar;
        }
        q7d q7dVar = new q7d();
        q7dVar.b = c;
        q7dVar.a = r7dVar;
        return q7dVar;
    }

    @Override // v7d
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
