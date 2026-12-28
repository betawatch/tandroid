// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class nq7 implements jc1, tlf {
    public final lc1 a;
    public final /* synthetic */ oq7 b;

    public nq7(oq7 oq7Var, lc1 lc1Var) {
        this.b = oq7Var;
        this.a = lc1Var;
    }

    @Override // tlf
    public final void a(p7a p7aVar, int i) {
        this.a.a(p7aVar, i);
    }

    @Override // jc1
    public final lv2 b(Object obj, mx4 mx4Var) {
        oq7 oq7Var = this.b;
        kc1 kc1Var = new kc1(oq7Var, this);
        lv2 E = this.a.E((j4f) obj, kc1Var);
        if (E != null) {
            oq7.h.set(oq7Var, null);
        }
        return E;
    }

    @Override // jc1
    public final void e(Object obj) {
        this.a.e(obj);
    }

    @Override // uy2
    public final hz2 getContext() {
        return this.a.e;
    }

    @Override // uy2
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
