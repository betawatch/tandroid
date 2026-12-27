// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qzb implements ozb {
    public static final d70 d = new d70(7);
    public final Object a = new Object();
    public volatile ozb b;
    public Object c;

    public qzb(ozb ozbVar) {
        this.b = ozbVar;
    }

    @Override // ozb
    public final Object get() {
        ozb ozbVar = this.b;
        d70 d70Var = d;
        if (ozbVar != d70Var) {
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
