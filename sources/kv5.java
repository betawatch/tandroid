// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class kv5 extends b5f {
    public int b;
    public Object c;
    public final /* synthetic */ b5f d;

    public kv5(b5f b5fVar) {
        super((byte) 0);
        this.d = b5fVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b > 0 || this.d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.b;
        if (i <= 0) {
            iz7 iz7Var = (iz7) this.d.next();
            this.c = iz7Var.a;
            i = iz7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
