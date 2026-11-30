// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qnf extends oof {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ oof r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qnf(oof oofVar, int i, int i2) {
        super((byte) 3);
        this.r = oofVar;
        this.h = i;
        this.n = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        icf.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // fid
    public final int i() {
        return this.r.j() + this.h + this.n;
    }

    @Override // fid
    public final int j() {
        return this.r.j() + this.h;
    }

    @Override // fid
    public final Object[] k() {
        return this.r.k();
    }

    @Override // oof, java.util.List
    /* renamed from: l */
    public final oof subList(int i, int i2) {
        icf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
