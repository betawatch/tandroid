// default package

import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ps5 extends ufc {
    public int b;
    public Object c;
    public final /* synthetic */ ufc d;

    public ps5(ufc ufcVar) {
        super((byte) 0);
        this.d = ufcVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b > 0 || this.d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.b;
        if (i <= 0) {
            sv7 sv7Var = (sv7) this.d.next();
            this.c = sv7Var.a;
            i = sv7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
