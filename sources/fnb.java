// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class fnb implements dnb {
    public static final o50 d = new o50(7);
    public final Object a = new Object();
    public volatile dnb b;
    public Object c;

    public fnb(dnb dnbVar) {
        this.b = dnbVar;
    }

    @Override // dnb
    public final Object get() {
        dnb dnbVar = this.b;
        o50 o50Var = d;
        if (dnbVar != o50Var) {
            synchronized (this.a) {
                if (this.b != o50Var) {
                    Object obj = this.b.get();
                    this.c = obj;
                    this.b = o50Var;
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
