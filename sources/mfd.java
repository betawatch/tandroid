// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class mfd extends nfd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ nfd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mfd(nfd nfdVar, int i, int i2) {
        super((byte) 1);
        this.w = nfdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        maf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // sad
    public final int m() {
        return this.w.n() + this.r + this.s;
    }

    @Override // sad
    public final int n() {
        return this.w.n() + this.r;
    }

    @Override // sad
    public final Object[] o() {
        return this.w.o();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // nfd, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final nfd subList(int i, int i2) {
        maf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
