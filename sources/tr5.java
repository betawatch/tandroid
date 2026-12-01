// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
