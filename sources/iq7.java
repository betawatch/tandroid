// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class iq7 implements hc1, azc {
    public final jc1 a;
    public final /* synthetic */ jq7 b;

    public iq7(jq7 jq7Var, jc1 jc1Var) {
        this.b = jq7Var;
        this.a = jc1Var;
    }

    @Override // azc
    public final void a(f8a f8aVar, int i) {
        this.a.a(f8aVar, i);
    }

    @Override // hc1
    public final yk9 b(Object obj, iw4 iw4Var) {
        jq7 jq7Var = this.b;
        ic1 ic1Var = new ic1(jq7Var, this);
        yk9 E = this.a.E((mjc) obj, ic1Var);
        if (E != null) {
            jq7.h.set(jq7Var, null);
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
