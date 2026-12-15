// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class h5a extends bue {
    public final /* synthetic */ l5a a;

    public h5a(l5a l5aVar) {
        this.a = l5aVar;
    }

    @Override // bue
    public final boolean a(int i, int i2) {
        l5a l5aVar = this.a;
        return ((i5a) l5aVar.n.get(i)).equals(l5aVar.r.get(i2));
    }

    @Override // bue
    public final boolean b(int i, int i2) {
        l5a l5aVar = this.a;
        return ((i5a) l5aVar.n.get(i)).a.h == ((i5a) l5aVar.r.get(i2)).a.h;
    }

    @Override // bue
    public final int c() {
        return this.a.r.size();
    }

    @Override // bue
    public final int d() {
        return this.a.n.size();
    }
}
