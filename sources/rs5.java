// default package

import j$.util.Objects;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class rs5 extends vfc {
    public int b;
    public Object c;
    public final /* synthetic */ vfc d;

    public rs5(vfc vfcVar) {
        super((byte) 0);
        this.d = vfcVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b > 0 || this.d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.b;
        if (i <= 0) {
            tv7 tv7Var = (tv7) this.d.next();
            this.c = tv7Var.a;
            i = tv7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
