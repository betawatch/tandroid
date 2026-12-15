// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class gfd implements kfd {
    public static final Object c = new Object();
    public volatile hfd a;
    public volatile Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public static gfd b(hfd hfdVar) {
        if (hfdVar instanceof gfd) {
            return (gfd) hfdVar;
        }
        gfd gfdVar = new gfd();
        gfdVar.b = c;
        gfdVar.a = hfdVar;
        return gfdVar;
    }

    @Override // lfd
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
