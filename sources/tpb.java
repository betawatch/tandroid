// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class tpb implements rpb {
    public static final u50 d = new u50(7);
    public final Object a = new Object();
    public volatile rpb b;
    public Object c;

    public tpb(rpb rpbVar) {
        this.b = rpbVar;
    }

    @Override // rpb
    public final Object get() {
        rpb rpbVar = this.b;
        u50 u50Var = d;
        if (rpbVar != u50Var) {
            synchronized (this.a) {
                if (this.b != u50Var) {
                    Object obj = this.b.get();
                    this.c = obj;
                    this.b = u50Var;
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
