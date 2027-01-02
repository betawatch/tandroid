// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class oo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ro0 b;

    public /* synthetic */ oo0(ro0 ro0Var, byte b) {
        this.a = b;
        this.b = ro0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ro0 ro0Var = this.b;
        switch (b) {
            case 0:
                ro0Var.dismiss();
                break;
            default:
                ro0Var.onBackPressed();
                break;
        }
    }
}
