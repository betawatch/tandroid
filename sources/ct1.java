// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ct1 extends k27 {
    public final /* synthetic */ gw1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ct1(gw1 gw1Var, es1 es1Var, hs1 hs1Var) {
        super(es1Var, hs1Var);
        this.l = gw1Var;
    }

    @Override // k27
    public final void e(int i) {
        if (this.l.sb) {
            if (i == 0) {
                i = 1;
            } else if (i == 1) {
                i = 0;
            }
        }
        this.b = i;
    }
}
