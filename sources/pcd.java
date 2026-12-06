// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class pcd extends qcd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ qcd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pcd(qcd qcdVar, int i, int i2) {
        super((byte) 0);
        this.w = qcdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ecf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // ncd
    public final int i() {
        return this.w.j() + this.r + this.s;
    }

    @Override // ncd
    public final int j() {
        return this.w.j() + this.r;
    }

    @Override // ncd
    public final Object[] k() {
        return this.w.k();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // qcd, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final qcd subList(int i, int i2) {
        ecf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
