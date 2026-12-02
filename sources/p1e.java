// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class p1e extends w1e {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ w1e e;

    public p1e(w1e w1eVar, int i, int i2) {
        this.e = w1eVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        wbf.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // j1e
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // j1e
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // j1e
    public final Object[] l() {
        return this.e.l();
    }

    @Override // w1e, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final w1e subList(int i, int i2) {
        wbf.b(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
