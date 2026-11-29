// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class oib implements mib {
    public static final l50 d = new l50(7);
    public final Object a = new Object();
    public volatile mib b;
    public Object c;

    public oib(mib mibVar) {
        this.b = mibVar;
    }

    @Override // mib
    public final Object get() {
        mib mibVar = this.b;
        l50 l50Var = d;
        if (mibVar != l50Var) {
            synchronized (this.a) {
                if (this.b != l50Var) {
                    Object obj = this.b.get();
                    this.c = obj;
                    this.b = l50Var;
                    return obj;
                }
            }
        }
        return this.c;
    }

    public final String toString() {
        Object obj = this.b;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == d) {
            obj = "<supplier that returned " + this.c + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
