// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nk9 b;

    public /* synthetic */ lk9(nk9 nk9Var, byte b) {
        this.a = b;
        this.b = nk9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nk9 nk9Var = this.b;
        switch (b) {
            case 0:
                int i = nk9Var.a;
                ok9 ok9Var = nk9Var.w;
                if (i != 0) {
                    ok9Var.onBackPressed();
                    break;
                } else {
                    ok9Var.dismiss();
                    break;
                }
            default:
                bm.H3(nk9Var.n.d);
                break;
        }
    }
}
