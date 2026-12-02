// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
