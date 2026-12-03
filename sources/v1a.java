// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class v1a extends rpe {
    public final /* synthetic */ z1a a;

    public v1a(z1a z1aVar) {
        this.a = z1aVar;
    }

    @Override // rpe
    public final boolean a(int i, int i2) {
        z1a z1aVar = this.a;
        return ((w1a) z1aVar.n.get(i)).equals(z1aVar.r.get(i2));
    }

    @Override // rpe
    public final boolean b(int i, int i2) {
        z1a z1aVar = this.a;
        return ((w1a) z1aVar.n.get(i)).a.h == ((w1a) z1aVar.r.get(i2)).a.h;
    }

    @Override // rpe
    public final int c() {
        return this.a.r.size();
    }

    @Override // rpe
    public final int d() {
        return this.a.n.size();
    }
}
