// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class iv5 extends b5f {
    public final b5f b;
    public Object c;
    public b5f d;

    public iv5(ev5 ev5Var) {
        super((byte) 0);
        this.b = ev5Var.e.entrySet().iterator();
        this.c = null;
        this.d = q16.e;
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
            this.d = ((yu5) entry.getValue()).iterator();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new zu5(obj, this.d.next());
    }
}
