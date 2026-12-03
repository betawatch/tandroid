// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class se5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ te5 b;

    public /* synthetic */ se5(te5 te5Var, byte b) {
        this.a = b;
        this.b = te5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        te5 te5Var = this.b;
        switch (b) {
            case 0:
                int width = te5Var.getWidth();
                int height = te5Var.getHeight();
                if (te5Var.w && !te5Var.y && width > 0 && height > 0 && !te5Var.a.isEmpty() && te5Var.F > 0.0f && te5Var.b() && Math.abs(Math.log((width / height) / te5Var.F)) > 0.06d) {
                    te5Var.f(true);
                    break;
                }
                break;
            default:
                if (te5Var.y) {
                    te5Var.g();
                    te5Var.post(new se5(te5Var, (byte) 0));
                    break;
                }
                break;
        }
    }
}
