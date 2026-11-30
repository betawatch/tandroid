// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class c0a extends lne {
    public final /* synthetic */ g0a a;

    public c0a(g0a g0aVar) {
        this.a = g0aVar;
    }

    @Override // lne
    public final boolean a(int i, int i2) {
        g0a g0aVar = this.a;
        return ((d0a) g0aVar.n.get(i)).equals(g0aVar.r.get(i2));
    }

    @Override // lne
    public final boolean b(int i, int i2) {
        g0a g0aVar = this.a;
        return ((d0a) g0aVar.n.get(i)).a.h == ((d0a) g0aVar.r.get(i2)).a.h;
    }

    @Override // lne
    public final int c() {
        return this.a.r.size();
    }

    @Override // lne
    public final int d() {
        return this.a.n.size();
    }
}
