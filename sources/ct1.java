// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ct1 extends l27 {
    public final /* synthetic */ gw1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ct1(gw1 gw1Var, es1 es1Var, hs1 hs1Var) {
        super(es1Var, hs1Var);
        this.l = gw1Var;
    }

    @Override // l27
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
