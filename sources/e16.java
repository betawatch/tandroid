// default package

import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class e16 extends wtc {
    public int b;
    public Object c;
    public final /* synthetic */ wtc d;

    public e16(wtc wtcVar) {
        super((byte) 0);
        this.d = wtcVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b > 0 || this.d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.b;
        if (i <= 0) {
            g68 g68Var = (g68) this.d.next();
            this.c = g68Var.a;
            i = g68Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
