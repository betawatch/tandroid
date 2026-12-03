// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class us1 extends e07 {
    public final /* synthetic */ cw1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public us1(cw1 cw1Var, xr1 xr1Var, as1 as1Var) {
        super(xr1Var, as1Var);
        this.x = cw1Var;
    }

    @Override // e07
    public final void p(int i) {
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
