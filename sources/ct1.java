// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ct1 extends n27 {
    public final /* synthetic */ gw1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ct1(gw1 gw1Var, es1 es1Var, hs1 hs1Var) {
        super(es1Var, hs1Var);
        this.l = gw1Var;
    }

    @Override // n27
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
