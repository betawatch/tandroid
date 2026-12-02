// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class klb implements ilb {
    public static final i50 d = new i50(7);
    public final Object a = new Object();
    public volatile ilb b;
    public Object c;

    public klb(ilb ilbVar) {
        this.b = ilbVar;
    }

    @Override // ilb
    public final Object get() {
        ilb ilbVar = this.b;
        i50 i50Var = d;
        if (ilbVar != i50Var) {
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
