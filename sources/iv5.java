// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class iv5 extends fkc {
    public int b;
    public Object c;
    public final /* synthetic */ fkc d;

    public iv5(fkc fkcVar) {
        super((byte) 0);
        this.d = fkcVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b > 0 || this.d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.b;
        if (i <= 0) {
            ez7 ez7Var = (ez7) this.d.next();
            this.c = ez7Var.a;
            i = ez7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
