// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ncd implements rcd {
    public static final Object c = new Object();
    public volatile ocd a;
    public volatile Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public static ncd b(ocd ocdVar) {
        if (ocdVar instanceof ncd) {
            return (ncd) ocdVar;
        }
        ncd ncdVar = new ncd();
        ncdVar.b = c;
        ncdVar.a = ocdVar;
        return ncdVar;
    }

    @Override // scd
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
