// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class us1 extends e07 {
    public final /* synthetic */ cw1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public us1(cw1 cw1Var, xr1 xr1Var, as1 as1Var) {
        super(xr1Var, as1Var);
        this.x = cw1Var;
    }

    @Override // e07
    public final void o(int i) {
        if (this.x.pb) {
            if (i == 0) {
                i = 1;
            } else if (i == 1) {
                i = 0;
            }
        }
        this.b = i;
    }
}
