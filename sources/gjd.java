// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class gjd extends ijd {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ ijd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gjd(ijd ijdVar, int i, int i2) {
        super((byte) 0);
        this.r = ijdVar;
        this.h = i;
        this.n = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        vbf.a(i, this.n);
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

    @Override // ijd, java.util.List
    /* renamed from: l */
    public final ijd subList(int i, int i2) {
        vbf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
