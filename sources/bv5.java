// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class bv5 extends ujc {
    public final ujc b;
    public Object c;
    public ujc d;

    public bv5(xu5 xu5Var) {
        super((byte) 0);
        ki9 ki9Var = xu5Var.e;
        iv5 iv5Var = ki9Var.a;
        if (iv5Var == null) {
            iv5Var = ki9Var.c();
            ki9Var.a = iv5Var;
        }
        this.b = iv5Var.iterator();
        this.c = null;
        this.d = z06.e;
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
            this.d = ((qu5) entry.getValue()).iterator();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new ru5(obj, this.d.next());
    }
}
