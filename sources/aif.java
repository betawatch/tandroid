// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class aif extends ikf {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ ikf r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aif(ikf ikfVar, int i, int i2) {
        super((byte) 2);
        this.r = ikfVar;
        this.h = i;
        this.n = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        aff.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // dmd
    public final int i() {
        return this.r.j() + this.h + this.n;
    }

    @Override // dmd
    public final int j() {
        return this.r.j() + this.h;
    }

    @Override // dmd
    public final Object[] k() {
        return this.r.k();
    }

    @Override // ikf, java.util.List
    /* renamed from: l */
    public final ikf subList(int i, int i2) {
        aff.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
