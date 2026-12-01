// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class f1a extends soe {
    public final /* synthetic */ j1a a;

    public f1a(j1a j1aVar) {
        this.a = j1aVar;
    }

    @Override // soe
    public final boolean a(int i, int i2) {
        j1a j1aVar = this.a;
        return ((g1a) j1aVar.n.get(i)).equals(j1aVar.r.get(i2));
    }

    @Override // soe
    public final boolean b(int i, int i2) {
        j1a j1aVar = this.a;
        return ((g1a) j1aVar.n.get(i)).a.h == ((g1a) j1aVar.r.get(i2)).a.h;
    }

    @Override // soe
    public final int c() {
        return this.a.r.size();
    }

    @Override // soe
    public final int d() {
        return this.a.n.size();
    }
}
