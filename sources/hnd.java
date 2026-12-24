// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class hnd extends ind {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ ind w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hnd(ind indVar, int i, int i2) {
        super((byte) 1);
        this.w = indVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        iif.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // oid
    public final int m() {
        return this.w.n() + this.r + this.s;
    }

    @Override // oid
    public final int n() {
        return this.w.n() + this.r;
    }

    @Override // oid
    public final Object[] o() {
        return this.w.o();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // ind, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final ind subList(int i, int i2) {
        iif.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
