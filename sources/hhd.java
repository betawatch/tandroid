// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class hhd extends ihd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ ihd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hhd(ihd ihdVar, int i, int i2) {
        super((byte) 1);
        this.w = ihdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        jcf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // ncd
    public final int m() {
        return this.w.n() + this.r + this.s;
    }

    @Override // ncd
    public final int n() {
        return this.w.n() + this.r;
    }

    @Override // ncd
    public final Object[] o() {
        return this.w.o();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // ihd, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final ihd subList(int i, int i2) {
        jcf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
