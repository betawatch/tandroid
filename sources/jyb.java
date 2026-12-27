// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jyb implements hyb {
    public static final d70 d = new d70(7);
    public final Object a = new Object();
    public volatile hyb b;
    public Object c;

    public jyb(hyb hybVar) {
        this.b = hybVar;
    }

    @Override // hyb
    public final Object get() {
        hyb hybVar = this.b;
        d70 d70Var = d;
        if (hybVar != d70Var) {
            synchronized (this.a) {
                if (this.b != d70Var) {
                    Object obj = this.b.get();
                    this.c = obj;
                    this.b = d70Var;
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
