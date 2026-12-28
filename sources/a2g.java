// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class a2g implements e2g {
    public static final Object c = new Object();
    public volatile b2g a;
    public volatile Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public static a2g b(b2g b2gVar) {
        if (b2gVar instanceof a2g) {
            return (a2g) b2gVar;
        }
        a2g a2gVar = new a2g();
        a2gVar.b = c;
        a2gVar.a = b2gVar;
        return a2gVar;
    }

    @Override // f2g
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
