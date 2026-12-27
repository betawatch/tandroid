// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class iea extends uqg {
    public final /* synthetic */ mea a;

    public iea(mea meaVar) {
        this.a = meaVar;
    }

    @Override // uqg
    public final boolean a(int i, int i2) {
        mea meaVar = this.a;
        return ((jea) meaVar.n.get(i)).equals(meaVar.r.get(i2));
    }

    @Override // uqg
    public final boolean b(int i, int i2) {
        mea meaVar = this.a;
        return ((jea) meaVar.n.get(i)).a.h == ((jea) meaVar.r.get(i2)).a.h;
    }

    @Override // uqg
    public final int c() {
        return this.a.r.size();
    }

    @Override // uqg
    public final int d() {
        return this.a.n.size();
    }
}
