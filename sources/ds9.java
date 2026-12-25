// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ds9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fs9 b;

    public /* synthetic */ ds9(fs9 fs9Var, byte b) {
        this.a = b;
        this.b = fs9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fs9 fs9Var = this.b;
        switch (b) {
            case 0:
                int i = fs9Var.a;
                gs9 gs9Var = fs9Var.w;
                if (i != 0) {
                    gs9Var.onBackPressed();
                    break;
                } else {
                    gs9Var.dismiss();
                    break;
                }
            default:
                cn.I3(fs9Var.n.d);
                break;
        }
    }
}
