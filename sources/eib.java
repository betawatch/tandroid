// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class eib implements cib {
    public static final l40 d = new l40(7);
    public final Object a = new Object();
    public volatile cib b;
    public Object c;

    public eib(cib cibVar) {
        this.b = cibVar;
    }

    @Override // cib
    public final Object get() {
        cib cibVar = this.b;
        l40 l40Var = d;
        if (cibVar != l40Var) {
            synchronized (this.a) {
                if (this.b != l40Var) {
                    Object obj = this.b.get();
                    this.c = obj;
                    this.b = l40Var;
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
