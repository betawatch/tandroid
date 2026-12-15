// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gh5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hh5 b;

    public /* synthetic */ gh5(hh5 hh5Var, byte b) {
        this.a = b;
        this.b = hh5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hh5 hh5Var = this.b;
        switch (b) {
            case 0:
                int width = hh5Var.getWidth();
                int height = hh5Var.getHeight();
                if (hh5Var.w && !hh5Var.y && width > 0 && height > 0 && !hh5Var.a.isEmpty() && hh5Var.F > 0.0f && hh5Var.b() && Math.abs(Math.log((width / height) / hh5Var.F)) > 0.06d) {
                    hh5Var.f(true);
                    break;
                }
                break;
            default:
                if (hh5Var.y) {
                    hh5Var.g();
                    hh5Var.post(new gh5(hh5Var, (byte) 0));
                    break;
                }
                break;
        }
    }
}
