// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class nr7 implements ec1, l2d {
    public final gc1 a;
    public final /* synthetic */ or7 b;

    public nr7(or7 or7Var, gc1 gc1Var) {
        this.b = or7Var;
        this.a = gc1Var;
    }

    @Override // l2d
    public final void a(daa daaVar, int i) {
        this.a.a(daaVar, i);
    }

    @Override // ec1
    public final kf3 b(Object obj, qw4 qw4Var) {
        or7 or7Var = this.b;
        fc1 fc1Var = new fc1(or7Var, this);
        kf3 E = this.a.E((emc) obj, fc1Var);
        if (E != null) {
            or7.h.set(or7Var, null);
        }
        return E;
    }

    @Override // ec1
    public final void e(Object obj) {
        this.a.e(obj);
    }

    @Override // nz2
    public final a03 getContext() {
        return this.a.e;
    }

    @Override // nz2
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
