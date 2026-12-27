// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jda extends jpg {
    public final /* synthetic */ nda a;

    public jda(nda ndaVar) {
        this.a = ndaVar;
    }

    @Override // jpg
    public final boolean a(int i, int i2) {
        nda ndaVar = this.a;
        return ((kda) ndaVar.n.get(i)).equals(ndaVar.r.get(i2));
    }

    @Override // jpg
    public final boolean b(int i, int i2) {
        nda ndaVar = this.a;
        return ((kda) ndaVar.n.get(i)).a.h == ((kda) ndaVar.r.get(i2)).a.h;
    }

    @Override // jpg
    public final int c() {
        return this.a.r.size();
    }

    @Override // jpg
    public final int d() {
        return this.a.n.size();
    }
}
