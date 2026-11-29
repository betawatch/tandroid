// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pq5 extends xcc {
    public final xcc b;
    public Object c;
    public xcc d;

    public pq5(lq5 lq5Var) {
        super((byte) 0);
        gc9 gc9Var = lq5Var.e;
        wq5 wq5Var = gc9Var.a;
        if (wq5Var == null) {
            wq5Var = gc9Var.c();
            gc9Var.a = wq5Var;
        }
        this.b = wq5Var.iterator();
        this.c = null;
        this.d = kw5.e;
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
            this.d = ((eq5) entry.getValue()).iterator();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new fq5(obj, this.d.next());
    }
}
