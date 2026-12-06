// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class n3a extends mre {
    public final /* synthetic */ r3a a;

    public n3a(r3a r3aVar) {
        this.a = r3aVar;
    }

    @Override // mre
    public final boolean a(int i, int i2) {
        r3a r3aVar = this.a;
        return ((o3a) r3aVar.n.get(i)).equals(r3aVar.r.get(i2));
    }

    @Override // mre
    public final boolean b(int i, int i2) {
        r3a r3aVar = this.a;
        return ((o3a) r3aVar.n.get(i)).a.h == ((o3a) r3aVar.r.get(i2)).a.h;
    }

    @Override // mre
    public final int c() {
        return this.a.r.size();
    }

    @Override // mre
    public final int d() {
        return this.a.n.size();
    }
}
