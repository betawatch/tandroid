// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class gv5 extends fkc {
    public final fkc b;
    public Object c;
    public fkc d;

    public gv5(cv5 cv5Var) {
        super((byte) 0);
        qi9 qi9Var = cv5Var.e;
        nv5 nv5Var = qi9Var.a;
        if (nv5Var == null) {
            nv5Var = qi9Var.c();
            qi9Var.a = nv5Var;
        }
        this.b = nv5Var.iterator();
        this.c = null;
        this.d = e16.e;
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
            this.d = ((vu5) entry.getValue()).iterator();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new wu5(obj, this.d.next());
    }
}
