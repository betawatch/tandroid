// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class baf implements faf {
    public static final Object c = new Object();
    public volatile caf a;
    public volatile Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public static baf b(caf cafVar) {
        if (cafVar instanceof baf) {
            return (baf) cafVar;
        }
        baf bafVar = new baf();
        bafVar.b = c;
        bafVar.a = cafVar;
        return bafVar;
    }

    @Override // gaf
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
