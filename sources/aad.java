// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class aad implements ead {
    public static final Object c = new Object();
    public volatile bad a;
    public volatile Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public static aad b(bad badVar) {
        if (badVar instanceof aad) {
            return (aad) badVar;
        }
        aad aadVar = new aad();
        aadVar.b = c;
        aadVar.a = badVar;
        return aadVar;
    }

    @Override // fad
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
