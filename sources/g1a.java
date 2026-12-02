// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class g1a extends toe {
    public final /* synthetic */ k1a a;

    public g1a(k1a k1aVar) {
        this.a = k1aVar;
    }

    @Override // toe
    public final boolean a(int i, int i2) {
        k1a k1aVar = this.a;
        return ((h1a) k1aVar.n.get(i)).equals(k1aVar.r.get(i2));
    }

    @Override // toe
    public final boolean b(int i, int i2) {
        k1a k1aVar = this.a;
        return ((h1a) k1aVar.n.get(i)).a.h == ((h1a) k1aVar.r.get(i2)).a.h;
    }

    @Override // toe
    public final int c() {
        return this.a.r.size();
    }

    @Override // toe
    public final int d() {
        return this.a.n.size();
    }
}
