// default package

import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class dv5 extends ujc {
    public int b;
    public Object c;
    public final /* synthetic */ ujc d;

    public dv5(ujc ujcVar) {
        super((byte) 0);
        this.d = ujcVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b > 0 || this.d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.b;
        if (i <= 0) {
            yy7 yy7Var = (yy7) this.d.next();
            this.c = yy7Var.a;
            i = yy7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
