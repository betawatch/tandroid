// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b38 implements fe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f38 b;

    public /* synthetic */ b38(f38 f38Var, byte b) {
        this.a = b;
        this.b = f38Var;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        f38 f38Var = this.b;
        switch (b) {
            case 0:
                f38Var.c(true);
                f38Var.R.N1(null, 0, true);
                break;
            default:
                f38Var.c(true);
                f38Var.R.finishFragment();
                break;
        }
    }
}
