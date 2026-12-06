// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tcd implements xcd {
    public static final Object c = new Object();
    public volatile ucd a;
    public volatile Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public static tcd b(ucd ucdVar) {
        if (ucdVar instanceof tcd) {
            return (tcd) ucdVar;
        }
        tcd tcdVar = new tcd();
        tcdVar.b = c;
        tcdVar.a = ucdVar;
        return tcdVar;
    }

    @Override // ycd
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
