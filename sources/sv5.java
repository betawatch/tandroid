// default package

import j$.util.Objects;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class sv5 extends xmc {
    public int b;
    public Object c;
    public final /* synthetic */ xmc d;

    public sv5(xmc xmcVar) {
        super((byte) 0);
        this.d = xmcVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b > 0 || this.d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.b;
        if (i <= 0) {
            i08 i08Var = (i08) this.d.next();
            this.c = i08Var.a;
            i = i08Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
