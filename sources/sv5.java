// default package

import j$.util.Objects;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
