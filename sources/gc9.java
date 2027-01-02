// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gc9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hc9 b;

    public /* synthetic */ gc9(hc9 hc9Var, byte b) {
        this.a = b;
        this.b = hc9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hc9 hc9Var = this.b;
        switch (b) {
            case 0:
                int i = hc9Var.a;
                ic9 ic9Var = hc9Var.w;
                if (i != 0) {
                    ic9Var.onBackPressed();
                    break;
                } else {
                    ic9Var.dismiss();
                    break;
                }
            default:
                pm.J3(hc9Var.n.d);
                break;
        }
    }
}
