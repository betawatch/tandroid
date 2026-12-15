// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ct1 extends h27 {
    public final /* synthetic */ gw1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ct1(gw1 gw1Var, es1 es1Var, hs1 hs1Var) {
        super(es1Var, hs1Var);
        this.l = gw1Var;
    }

    @Override // h27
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
