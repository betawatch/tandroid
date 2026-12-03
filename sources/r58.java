// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r58 implements md {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w58 b;

    public /* synthetic */ r58(w58 w58Var, byte b) {
        this.a = b;
        this.b = w58Var;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        w58 w58Var = this.b;
        switch (b) {
            case 0:
                w58Var.c(true);
                w58Var.R.N1(null, 0, true);
                break;
            default:
                w58Var.c(true);
                w58Var.R.finishFragment();
                break;
        }
    }
}
