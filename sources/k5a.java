// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class k5a extends fue {
    public final /* synthetic */ o5a a;

    public k5a(o5a o5aVar) {
        this.a = o5aVar;
    }

    @Override // fue
    public final boolean a(int i, int i2) {
        o5a o5aVar = this.a;
        return ((l5a) o5aVar.n.get(i)).equals(o5aVar.r.get(i2));
    }

    @Override // fue
    public final boolean b(int i, int i2) {
        o5a o5aVar = this.a;
        return ((l5a) o5aVar.n.get(i)).a.h == ((l5a) o5aVar.r.get(i2)).a.h;
    }

    @Override // fue
    public final int c() {
        return this.a.r.size();
    }

    @Override // fue
    public final int d() {
        return this.a.n.size();
    }
}
