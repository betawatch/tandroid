// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qda extends f6f {
    public final /* synthetic */ uda a;

    public qda(uda udaVar) {
        this.a = udaVar;
    }

    @Override // f6f
    public final boolean a(int i, int i2) {
        uda udaVar = this.a;
        return ((rda) udaVar.n.get(i)).equals(udaVar.r.get(i2));
    }

    @Override // f6f
    public final boolean b(int i, int i2) {
        uda udaVar = this.a;
        return ((rda) udaVar.n.get(i)).a.h == ((rda) udaVar.r.get(i2)).a.h;
    }

    @Override // f6f
    public final int c() {
        return this.a.r.size();
    }

    @Override // f6f
    public final int d() {
        return this.a.n.size();
    }
}
