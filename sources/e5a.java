// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class e5a extends rte {
    public final /* synthetic */ i5a a;

    public e5a(i5a i5aVar) {
        this.a = i5aVar;
    }

    @Override // rte
    public final boolean a(int i, int i2) {
        i5a i5aVar = this.a;
        return ((f5a) i5aVar.n.get(i)).equals(i5aVar.r.get(i2));
    }

    @Override // rte
    public final boolean b(int i, int i2) {
        i5a i5aVar = this.a;
        return ((f5a) i5aVar.n.get(i)).a.h == ((f5a) i5aVar.r.get(i2)).a.h;
    }

    @Override // rte
    public final int c() {
        return this.a.r.size();
    }

    @Override // rte
    public final int d() {
        return this.a.n.size();
    }
}
