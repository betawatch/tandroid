// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class n6e extends u6e {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ u6e e;

    public n6e(u6e u6eVar, int i, int i2) {
        this.e = u6eVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        xgf.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // h6e
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // h6e
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // h6e
    public final Object[] l() {
        return this.e.l();
    }

    @Override // u6e, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final u6e subList(int i, int i2) {
        xgf.b(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
