// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class uad extends vad {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ vad w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uad(vad vadVar, int i, int i2) {
        super((byte) 0);
        this.w = vadVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        gaf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // sad
    public final int i() {
        return this.w.j() + this.r + this.s;
    }

    @Override // sad
    public final int j() {
        return this.w.j() + this.r;
    }

    @Override // sad
    public final Object[] k() {
        return this.w.k();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // vad, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final vad subList(int i, int i2) {
        gaf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
