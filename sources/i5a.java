// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class i5a extends due {
    public final /* synthetic */ m5a a;

    public i5a(m5a m5aVar) {
        this.a = m5aVar;
    }

    @Override // due
    public final boolean a(int i, int i2) {
        m5a m5aVar = this.a;
        return ((j5a) m5aVar.n.get(i)).equals(m5aVar.r.get(i2));
    }

    @Override // due
    public final boolean b(int i, int i2) {
        m5a m5aVar = this.a;
        return ((j5a) m5aVar.n.get(i)).a.h == ((j5a) m5aVar.r.get(i2)).a.h;
    }

    @Override // due
    public final int c() {
        return this.a.r.size();
    }

    @Override // due
    public final int d() {
        return this.a.n.size();
    }
}
