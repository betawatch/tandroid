// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class rkb implements pkb {
    public static final v40 d = new v40(7);
    public final Object a = new Object();
    public volatile pkb b;
    public Object c;

    public rkb(pkb pkbVar) {
        this.b = pkbVar;
    }

    @Override // pkb
    public final Object get() {
        pkb pkbVar = this.b;
        v40 v40Var = d;
        if (pkbVar != v40Var) {
            synchronized (this.a) {
                if (this.b != v40Var) {
                    Object obj = this.b.get();
                    this.c = obj;
                    this.b = v40Var;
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
