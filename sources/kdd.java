// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class kdd extends ldd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ ldd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kdd(ldd lddVar, int i, int i2) {
        super((byte) 1);
        this.w = lddVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        i8f.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // q8d
    public final int m() {
        return this.w.n() + this.r + this.s;
    }

    @Override // q8d
    public final int n() {
        return this.w.n() + this.r;
    }

    @Override // q8d
    public final Object[] o() {
        return this.w.o();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // ldd, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final ldd subList(int i, int i2) {
        i8f.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
