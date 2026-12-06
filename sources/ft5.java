// default package

import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ft5 extends rhc {
    public int b;
    public Object c;
    public final /* synthetic */ rhc d;

    public ft5(rhc rhcVar) {
        super((byte) 0);
        this.d = rhcVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b > 0 || this.d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.b;
        if (i <= 0) {
            jx7 jx7Var = (jx7) this.d.next();
            this.c = jx7Var.a;
            i = jx7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
