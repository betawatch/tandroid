// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class tr5 extends afc {
    public final afc b;
    public Object c;
    public afc d;

    public tr5(pr5 pr5Var) {
        super((byte) 0);
        ie9 ie9Var = pr5Var.e;
        as5 as5Var = ie9Var.a;
        if (as5Var == null) {
            as5Var = ie9Var.c();
            ie9Var.a = as5Var;
        }
        this.b = as5Var.iterator();
        this.c = null;
        this.d = qx5.e;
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
            this.d = ((ir5) entry.getValue()).iterator();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new jr5(obj, this.d.next());
    }
}
