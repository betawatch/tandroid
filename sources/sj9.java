// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tj9 b;

    public /* synthetic */ sj9(tj9 tj9Var, byte b) {
        this.a = b;
        this.b = tj9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tj9 tj9Var = this.b;
        switch (b) {
            case 0:
                int i = tj9Var.a;
                uj9 uj9Var = tj9Var.w;
                if (i != 0) {
                    uj9Var.onBackPressed();
                    break;
                } else {
                    uj9Var.dismiss();
                    break;
                }
            default:
                nm.J3(tj9Var.n.d);
                break;
        }
    }
}
