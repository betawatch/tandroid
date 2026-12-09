// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class mdd implements qdd {
    public static final Object c = new Object();
    public volatile ndd a;
    public volatile Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public static mdd b(ndd nddVar) {
        if (nddVar instanceof mdd) {
            return (mdd) nddVar;
        }
        mdd mddVar = new mdd();
        mddVar.b = c;
        mddVar.a = nddVar;
        return mddVar;
    }

    @Override // rdd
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
