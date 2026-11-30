// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ljb implements jjb {
    public static final l40 d = new l40(7);
    public final Object a = new Object();
    public volatile jjb b;
    public Object c;

    public ljb(jjb jjbVar) {
        this.b = jjbVar;
    }

    @Override // jjb
    public final Object get() {
        jjb jjbVar = this.b;
        l40 l40Var = d;
        if (jjbVar != l40Var) {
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
