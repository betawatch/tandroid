// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b58 implements ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f58 b;

    public /* synthetic */ b58(f58 f58Var, byte b) {
        this.a = b;
        this.b = f58Var;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        f58 f58Var = this.b;
        switch (b) {
            case 0:
                f58Var.c(true);
                f58Var.R.M1(null, 0, true);
                break;
            default:
                f58Var.c(true);
                f58Var.R.finishFragment();
                break;
        }
    }
}
