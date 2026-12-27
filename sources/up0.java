// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class up0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yp0 b;

    public /* synthetic */ up0(yp0 yp0Var, byte b) {
        this.a = b;
        this.b = yp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yp0 yp0Var = this.b;
        switch (b) {
            case 0:
                yp0Var.dismiss();
                break;
            default:
                yp0Var.onBackPressed();
                break;
        }
    }
}
