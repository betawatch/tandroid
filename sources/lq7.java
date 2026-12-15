// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class lq7 implements hc1, ezc {
    public final jc1 a;
    public final /* synthetic */ mq7 b;

    public lq7(mq7 mq7Var, jc1 jc1Var) {
        this.b = mq7Var;
        this.a = jc1Var;
    }

    @Override // ezc
    public final void a(i8a i8aVar, int i) {
        this.a.a(i8aVar, i);
    }

    @Override // hc1
    public final bl9 b(Object obj, lw4 lw4Var) {
        mq7 mq7Var = this.b;
        ic1 ic1Var = new ic1(mq7Var, this);
        bl9 E = this.a.E((qjc) obj, ic1Var);
        if (E != null) {
            mq7.h.set(mq7Var, null);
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
