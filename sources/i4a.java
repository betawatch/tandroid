// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class i4a extends fse {
    public final /* synthetic */ m4a a;

    public i4a(m4a m4aVar) {
        this.a = m4aVar;
    }

    @Override // fse
    public final boolean a(int i, int i2) {
        m4a m4aVar = this.a;
        return ((j4a) m4aVar.n.get(i)).equals(m4aVar.r.get(i2));
    }

    @Override // fse
    public final boolean b(int i, int i2) {
        m4a m4aVar = this.a;
        return ((j4a) m4aVar.n.get(i)).a.h == ((j4a) m4aVar.r.get(i2)).a.h;
    }

    @Override // fse
    public final int c() {
        return this.a.r.size();
    }

    @Override // fse
    public final int d() {
        return this.a.n.size();
    }
}
