// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class a7d extends b7d {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ b7d w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7d(b7d b7dVar, int i, int i2) {
        super((byte) 0);
        this.w = b7dVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        i6f.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // y6d
    public final int i() {
        return this.w.j() + this.r + this.s;
    }

    @Override // y6d
    public final int j() {
        return this.w.j() + this.r;
    }

    @Override // y6d
    public final Object[] k() {
        return this.w.k();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // b7d, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final b7d subList(int i, int i2) {
        i6f.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
