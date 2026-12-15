// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ok9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qk9 b;

    public /* synthetic */ ok9(qk9 qk9Var, byte b) {
        this.a = b;
        this.b = qk9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qk9 qk9Var = this.b;
        switch (b) {
            case 0:
                int i = qk9Var.a;
                rk9 rk9Var = qk9Var.w;
                if (i != 0) {
                    rk9Var.onBackPressed();
                    break;
                } else {
                    rk9Var.dismiss();
                    break;
                }
            default:
                bm.H3(qk9Var.n.d);
                break;
        }
    }
}
