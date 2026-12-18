// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bda extends x4f {
    public final /* synthetic */ fda a;

    public bda(fda fdaVar) {
        this.a = fdaVar;
    }

    @Override // x4f
    public final boolean a(int i, int i2) {
        fda fdaVar = this.a;
        return ((cda) fdaVar.n.get(i)).equals(fdaVar.r.get(i2));
    }

    @Override // x4f
    public final boolean b(int i, int i2) {
        fda fdaVar = this.a;
        return ((cda) fdaVar.n.get(i)).a.h == ((cda) fdaVar.r.get(i2)).a.h;
    }

    @Override // x4f
    public final int c() {
        return this.a.r.size();
    }

    @Override // x4f
    public final int d() {
        return this.a.n.size();
    }
}
