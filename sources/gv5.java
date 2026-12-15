// default package

import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class gv5 extends dkc {
    public int b;
    public Object c;
    public final /* synthetic */ dkc d;

    public gv5(dkc dkcVar) {
        super((byte) 0);
        this.d = dkcVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b > 0 || this.d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.b;
        if (i <= 0) {
            cz7 cz7Var = (cz7) this.d.next();
            this.c = cz7Var.a;
            i = cz7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
