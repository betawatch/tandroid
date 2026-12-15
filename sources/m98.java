// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m98 implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q98 b;

    public /* synthetic */ m98(q98 q98Var, byte b) {
        this.a = b;
        this.b = q98Var;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        q98 q98Var = this.b;
        switch (b) {
            case 0:
                q98Var.c(true);
                q98Var.R.O1(null, 0, true);
                break;
            default:
                q98Var.c(true);
                q98Var.R.finishFragment();
                break;
        }
    }
}
