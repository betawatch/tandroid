// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qea extends k7f {
    public final /* synthetic */ uea a;

    public qea(uea ueaVar) {
        this.a = ueaVar;
    }

    @Override // k7f
    public final boolean a(int i, int i2) {
        uea ueaVar = this.a;
        return ((rea) ueaVar.n.get(i)).equals(ueaVar.r.get(i2));
    }

    @Override // k7f
    public final boolean b(int i, int i2) {
        uea ueaVar = this.a;
        return ((rea) ueaVar.n.get(i)).a.h == ((rea) ueaVar.r.get(i2)).a.h;
    }

    @Override // k7f
    public final int c() {
        return this.a.r.size();
    }

    @Override // k7f
    public final int d() {
        return this.a.n.size();
    }
}
