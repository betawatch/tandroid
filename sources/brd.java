// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class brd implements frd {
    public static final Object c = new Object();
    public volatile crd a;
    public volatile Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public static brd b(crd crdVar) {
        if (crdVar instanceof brd) {
            return (brd) crdVar;
        }
        brd brdVar = new brd();
        brdVar.b = c;
        brdVar.a = crdVar;
        return brdVar;
    }

    @Override // grd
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
