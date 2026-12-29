// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class aqb implements ypb {
    public static final o60 d = new o60(7);
    public final Object a = new Object();
    public volatile ypb b;
    public Object c;

    public aqb(ypb ypbVar) {
        this.b = ypbVar;
    }

    @Override // ypb
    public final Object get() {
        ypb ypbVar = this.b;
        o60 o60Var = d;
        if (ypbVar != o60Var) {
            synchronized (this.a) {
                if (this.b != o60Var) {
                    Object obj = this.b.get();
                    this.c = obj;
                    this.b = o60Var;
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
