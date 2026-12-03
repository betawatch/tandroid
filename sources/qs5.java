// default package

import j$.util.Objects;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class qs5 extends vfc {
    public int b;
    public Object c;
    public final /* synthetic */ vfc d;

    public qs5(vfc vfcVar) {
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
