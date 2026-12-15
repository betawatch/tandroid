// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class fq7 implements hc1, ryc {
    public final jc1 a;
    public final /* synthetic */ gq7 b;

    public fq7(gq7 gq7Var, jc1 jc1Var) {
        this.b = gq7Var;
        this.a = jc1Var;
    }

    @Override // ryc
    public final void a(c8a c8aVar, int i) {
        this.a.a(c8aVar, i);
    }

    @Override // hc1
    public final vk9 b(Object obj, gw4 gw4Var) {
        gq7 gq7Var = this.b;
        ic1 ic1Var = new ic1(gq7Var, this);
        vk9 E = this.a.E((fjc) obj, ic1Var);
        if (E != null) {
            gq7.h.set(gq7Var, null);
        }
        return E;
    }

    @Override // hc1
    public final void e(Object obj) {
        this.a.e(obj);
    }

    @Override // qz2
    public final d03 getContext() {
        return this.a.e;
    }

    @Override // qz2
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
