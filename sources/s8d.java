// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class s8d extends t8d {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ t8d w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s8d(t8d t8dVar, int i, int i2) {
        super((byte) 0);
        this.w = t8dVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        c8f.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // q8d
    public final int i() {
        return this.w.j() + this.r + this.s;
    }

    @Override // q8d
    public final int j() {
        return this.w.j() + this.r;
    }

    @Override // q8d
    public final Object[] k() {
        return this.w.k();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // t8d, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final t8d subList(int i, int i2) {
        c8f.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
