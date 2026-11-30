// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class lcf extends tef {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ tef r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lcf(tef tefVar, int i, int i2) {
        super((byte) 2);
        this.r = tefVar;
        this.h = i;
        this.n = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        g9f.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // ngd
    public final int i() {
        return this.r.j() + this.h + this.n;
    }

    @Override // ngd
    public final int j() {
        return this.r.j() + this.h;
    }

    @Override // ngd
    public final Object[] k() {
        return this.r.k();
    }

    @Override // tef, java.util.List
    /* renamed from: l */
    public final tef subList(int i, int i2) {
        g9f.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
