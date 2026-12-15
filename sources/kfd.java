// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class kfd implements ofd {
    public static final Object c = new Object();
    public volatile lfd a;
    public volatile Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public static kfd b(lfd lfdVar) {
        if (lfdVar instanceof kfd) {
            return (kfd) lfdVar;
        }
        kfd kfdVar = new kfd();
        kfdVar.b = c;
        kfdVar.a = lfdVar;
        return kfdVar;
    }

    @Override // pfd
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
