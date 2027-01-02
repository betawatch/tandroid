// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hdb implements fdb {
    public final Object a = new Object();
    public volatile fdb b;
    public Object c;

    public hdb(fdb fdbVar) {
        this.b = fdbVar;
    }

    @Override // fdb
    public final Object get() {
        if (this.b != null) {
            synchronized (this.a) {
                if (this.b != null) {
                    Object obj = this.b.get();
                    this.c = obj;
                    this.b = null;
                    return obj;
                }
            }
        }
        return this.c;
    }

    public final String toString() {
        Object obj = this.b;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == null) {
            obj = "<supplier that returned " + this.c + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
