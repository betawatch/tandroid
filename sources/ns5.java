// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ns5 extends ufc {
    public final ufc b;
    public Object c;
    public ufc d;

    public ns5(js5 js5Var) {
        super((byte) 0);
        xe9 xe9Var = js5Var.e;
        us5 us5Var = xe9Var.a;
        if (us5Var == null) {
            us5Var = xe9Var.c();
            xe9Var.a = us5Var;
        }
        this.b = us5Var.iterator();
        this.c = null;
        this.d = ky5.e;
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
            this.d = ((cs5) entry.getValue()).iterator();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new ds5(obj, this.d.next());
    }
}
