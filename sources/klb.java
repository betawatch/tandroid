// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class klb implements ilb {
    public static final j50 d = new j50(7);
    public final Object a = new Object();
    public volatile ilb b;
    public Object c;

    public klb(ilb ilbVar) {
        this.b = ilbVar;
    }

    @Override // ilb
    public final Object get() {
        ilb ilbVar = this.b;
        j50 j50Var = d;
        if (ilbVar != j50Var) {
            synchronized (this.a) {
                if (this.b != j50Var) {
                    Object obj = this.b.get();
                    this.c = obj;
                    this.b = j50Var;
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
