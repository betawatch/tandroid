// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ur5 extends yec {
    public final yec b;
    public Object c;
    public yec d;

    public ur5(qr5 qr5Var) {
        super((byte) 0);
        he9 he9Var = qr5Var.e;
        bs5 bs5Var = he9Var.a;
        if (bs5Var == null) {
            bs5Var = he9Var.c();
            he9Var.a = bs5Var;
        }
        this.b = bs5Var.iterator();
        this.c = null;
        this.d = rx5.e;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.d.hasNext() || this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.d.hasNext()) {
            Map.Entry entry = (Map.Entry) this.b.next();
            this.c = entry.getKey();
            this.d = ((jr5) entry.getValue()).iterator();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new kr5(obj, this.d.next());
    }
}
