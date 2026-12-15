// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class od6 {
    public final ld6 a;
    public final bnc b = new bnc(0.0f);
    public final bnc c = new bnc(0.0f);
    public final bnc d = new bnc(0.0f);
    public final bnc e = new bnc(0.0f);
    public final bnc f = new bnc(0.0f);
    public final bnc g = new bnc(0.0f);

    public od6(pd6 pd6Var, ld6 ld6Var) {
        this.a = ld6Var;
    }

    public final void a(int i, boolean z) {
        bnc bncVar = this.c;
        bnc bncVar2 = this.b;
        if (z) {
            bncVar2.c = i;
            bncVar.c = i > 0 ? 1.0f : 0.0f;
        } else {
            bncVar2.d(i);
            bncVar.d(i > 0 ? 1.0f : 0.0f);
        }
    }
}
