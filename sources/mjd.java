// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class mjd extends njd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ njd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mjd(njd njdVar, int i, int i2) {
        super((byte) 1);
        this.w = njdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        tef.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // red
    public final int m() {
        return this.w.n() + this.r + this.s;
    }

    @Override // red
    public final int n() {
        return this.w.n() + this.r;
    }

    @Override // red
    public final Object[] o() {
        return this.w.o();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // njd, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final njd subList(int i, int i2) {
        tef.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
