// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class bob implements znb {
    public static final t50 d = new t50(7);
    public final Object a = new Object();
    public volatile znb b;
    public Object c;

    public bob(znb znbVar) {
        this.b = znbVar;
    }

    @Override // znb
    public final Object get() {
        znb znbVar = this.b;
        t50 t50Var = d;
        if (znbVar != t50Var) {
            synchronized (this.a) {
                if (this.b != t50Var) {
                    Object obj = this.b.get();
                    this.c = obj;
                    this.b = t50Var;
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
