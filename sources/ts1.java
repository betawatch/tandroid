// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ts1 extends d07 {
    public final /* synthetic */ bw1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ts1(bw1 bw1Var, wr1 wr1Var, zr1 zr1Var) {
        super(wr1Var, zr1Var);
        this.x = bw1Var;
    }

    @Override // d07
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
