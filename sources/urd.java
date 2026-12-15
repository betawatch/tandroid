// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class urd extends xrd {
    public final transient int h;
    public final transient int n;
    public final /* synthetic */ xrd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public urd(xrd xrdVar, int i, int i2) {
        super((byte) 1);
        this.r = xrdVar;
        this.h = i;
        this.n = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        clf.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override // hod
    public final int i() {
        return this.r.j() + this.h + this.n;
    }

    @Override // hod
    public final int j() {
        return this.r.j() + this.h;
    }

    @Override // hod
    public final Object[] k() {
        return this.r.k();
    }

    @Override // xrd, java.util.List
    /* renamed from: l */
    public final xrd subList(int i, int i2) {
        clf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
