// default package

import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class cs5 extends vgf {
    public int b;
    public Object c;
    public final /* synthetic */ vgf d;

    public cs5(vgf vgfVar) {
        super((byte) 0);
        this.d = vgfVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b > 0 || this.d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.b;
        if (i <= 0) {
            hw7 hw7Var = (hw7) this.d.next();
            this.c = hw7Var.a;
            i = hw7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
