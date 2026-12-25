// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class rvd extends svd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ svd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rvd(svd svdVar, int i, int i2) {
        super((byte) 1);
        this.w = svdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        qrf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // vqd
    public final int m() {
        return this.w.n() + this.r + this.s;
    }

    @Override // vqd
    public final int n() {
        return this.w.n() + this.r;
    }

    @Override // vqd
    public final Object[] o() {
        return this.w.o();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // svd, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final svd subList(int i, int i2) {
        qrf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
