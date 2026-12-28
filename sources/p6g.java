// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class p6g extends q6g {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ q6g w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p6g(q6g q6gVar, int i, int i2) {
        super((byte) 1);
        this.w = q6gVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        e3i.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // u1g
    public final int m() {
        return this.w.n() + this.r + this.s;
    }

    @Override // u1g
    public final int n() {
        return this.w.n() + this.r;
    }

    @Override // u1g
    public final Object[] o() {
        return this.w.o();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // q6g, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final q6g subList(int i, int i2) {
        e3i.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
