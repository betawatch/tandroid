// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class kkd extends mkd {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ mkd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kkd(mkd mkdVar, int i, int i2) {
        super((byte) 0);
        this.r = mkdVar;
        this.h = i;
        this.n = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        adf.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // jjd
    public final int i() {
        return this.r.j() + this.h + this.n;
    }

    @Override // jjd
    public final int j() {
        return this.r.j() + this.h;
    }

    @Override // jjd
    public final Object[] k() {
        return this.r.k();
    }

    @Override // mkd, java.util.List
    /* renamed from: l */
    public final mkd subList(int i, int i2) {
        adf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
