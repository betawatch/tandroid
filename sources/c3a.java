// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class c3a extends hre {
    public final /* synthetic */ g3a a;

    public c3a(g3a g3aVar) {
        this.a = g3aVar;
    }

    @Override // hre
    public final boolean a(int i, int i2) {
        g3a g3aVar = this.a;
        return ((d3a) g3aVar.n.get(i)).equals(g3aVar.r.get(i2));
    }

    @Override // hre
    public final boolean b(int i, int i2) {
        g3a g3aVar = this.a;
        return ((d3a) g3aVar.n.get(i)).a.h == ((d3a) g3aVar.r.get(i2)).a.h;
    }

    @Override // hre
    public final int c() {
        return this.a.r.size();
    }

    @Override // hre
    public final int d() {
        return this.a.n.size();
    }
}
