// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c58 implements ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h58 b;

    public /* synthetic */ c58(h58 h58Var, byte b) {
        this.a = b;
        this.b = h58Var;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        h58 h58Var = this.b;
        switch (b) {
            case 0:
                h58Var.c(true);
                h58Var.R.N1(null, 0, true);
                break;
            default:
                h58Var.c(true);
                h58Var.R.finishFragment();
                break;
        }
    }
}
