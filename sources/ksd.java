// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ksd implements osd {
    public static final Object c = new Object();
    public volatile lsd a;
    public volatile Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public static ksd b(lsd lsdVar) {
        if (lsdVar instanceof ksd) {
            return (ksd) lsdVar;
        }
        ksd ksdVar = new ksd();
        ksdVar.b = c;
        ksdVar.a = lsdVar;
        return ksdVar;
    }

    @Override // psd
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
