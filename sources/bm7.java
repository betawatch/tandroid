// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class bm7 implements vb1, rrc {
    public final xb1 a;
    public final /* synthetic */ cm7 b;

    public bm7(cm7 cm7Var, xb1 xb1Var) {
        this.b = cm7Var;
        this.a = xb1Var;
    }

    @Override // rrc
    public final void a(a2a a2aVar, int i) {
        this.a.a(a2aVar, i);
    }

    @Override // vb1
    public final ky5 b(Object obj, mt4 mt4Var) {
        cm7 cm7Var = this.b;
        wb1 wb1Var = new wb1(cm7Var, this);
        ky5 E = this.a.E((icc) obj, wb1Var);
        if (E != null) {
            cm7.h.set(cm7Var, null);
        }
        return E;
    }

    @Override // vb1
    public final void e(Object obj) {
        this.a.e(obj);
    }

    @Override // fy2
    public final sy2 getContext() {
        return this.a.e;
    }

    @Override // fy2
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
