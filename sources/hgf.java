// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hgf extends igf {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ igf w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hgf(igf igfVar, int i, int i2) {
        super((byte) 1);
        this.w = igfVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        jch.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // kbf
    public final int m() {
        return this.w.n() + this.r + this.s;
    }

    @Override // kbf
    public final int n() {
        return this.w.n() + this.r;
    }

    @Override // kbf
    public final Object[] o() {
        return this.w.o();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // igf, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final igf subList(int i, int i2) {
        jch.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
