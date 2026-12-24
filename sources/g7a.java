// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class g7a extends hxe {
    public final /* synthetic */ k7a a;

    public g7a(k7a k7aVar) {
        this.a = k7aVar;
    }

    @Override // hxe
    public final boolean a(int i, int i2) {
        k7a k7aVar = this.a;
        return ((h7a) k7aVar.n.get(i)).equals(k7aVar.r.get(i2));
    }

    @Override // hxe
    public final boolean b(int i, int i2) {
        k7a k7aVar = this.a;
        return ((h7a) k7aVar.n.get(i)).a.h == ((h7a) k7aVar.r.get(i2)).a.h;
    }

    @Override // hxe
    public final int c() {
        return this.a.r.size();
    }

    @Override // hxe
    public final int d() {
        return this.a.n.size();
    }
}
