// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class uid implements yid {
    public static final Object c = new Object();
    public volatile vid a;
    public volatile Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public static uid b(vid vidVar) {
        if (vidVar instanceof uid) {
            return (uid) vidVar;
        }
        uid uidVar = new uid();
        uidVar.b = c;
        uidVar.a = vidVar;
        return uidVar;
    }

    @Override // zid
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
