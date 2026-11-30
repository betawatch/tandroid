// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ohd extends qhd {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ qhd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ohd(qhd qhdVar, int i, int i2) {
        super((byte) 0);
        this.r = qhdVar;
        this.h = i;
        this.n = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        caf.a(i, this.n);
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

    @Override // qhd, java.util.List
    /* renamed from: l */
    public final qhd subList(int i, int i2) {
        caf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
