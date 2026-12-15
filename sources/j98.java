// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j98 implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n98 b;

    public /* synthetic */ j98(n98 n98Var, byte b) {
        this.a = b;
        this.b = n98Var;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        n98 n98Var = this.b;
        switch (b) {
            case 0:
                n98Var.c(true);
                n98Var.R.O1(null, 0, true);
                break;
            default:
                n98Var.c(true);
                n98Var.R.finishFragment();
                break;
        }
    }
}
