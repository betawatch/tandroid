// default package

import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class fv5 extends bkc {
    public int b;
    public Object c;
    public final /* synthetic */ bkc d;

    public fv5(bkc bkcVar) {
        super((byte) 0);
        this.d = bkcVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b > 0 || this.d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.b;
        if (i <= 0) {
            bz7 bz7Var = (bz7) this.d.next();
            this.c = bz7Var.a;
            i = bz7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
