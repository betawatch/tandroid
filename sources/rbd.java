// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rbd extends sbd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ sbd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rbd(sbd sbdVar, int i, int i2) {
        super((byte) 1);
        this.w = sbdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        p6f.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // y6d
    public final int m() {
        return this.w.n() + this.r + this.s;
    }

    @Override // y6d
    public final int n() {
        return this.w.n() + this.r;
    }

    @Override // y6d
    public final Object[] o() {
        return this.w.o();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // sbd, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final sbd subList(int i, int i2) {
        p6f.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
