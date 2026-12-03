// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class jlb implements hlb {
    public static final i50 d = new i50(7);
    public final Object a = new Object();
    public volatile hlb b;
    public Object c;

    public jlb(hlb hlbVar) {
        this.b = hlbVar;
    }

    @Override // hlb
    public final Object get() {
        hlb hlbVar = this.b;
        i50 i50Var = d;
        if (hlbVar != i50Var) {
            synchronized (this.a) {
                if (this.b != i50Var) {
                    Object obj = this.b.get();
                    this.c = obj;
                    this.b = i50Var;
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
