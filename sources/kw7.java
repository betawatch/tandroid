// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class kw7 implements yc1, n9d {
    public final ad1 a;
    public final /* synthetic */ lw7 b;

    public kw7(lw7 lw7Var, ad1 ad1Var) {
        this.b = lw7Var;
        this.a = ad1Var;
    }

    @Override // n9d
    public final void a(bga bgaVar, int i) {
        this.a.a(bgaVar, i);
    }

    @Override // yc1
    public final cv3 b(Object obj, n05 n05Var) {
        lw7 lw7Var = this.b;
        zc1 zc1Var = new zc1(lw7Var, this);
        cv3 E = this.a.E((fsc) obj, zc1Var);
        if (E != null) {
            lw7.h.set(lw7Var, null);
        }
        return E;
    }

    @Override // yc1
    public final void e(Object obj) {
        this.a.e(obj);
    }

    @Override // v03
    public final i13 getContext() {
        return this.a.e;
    }

    @Override // v03
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
