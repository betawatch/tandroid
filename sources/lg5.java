// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lg5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mg5 b;

    public /* synthetic */ lg5(mg5 mg5Var, byte b) {
        this.a = b;
        this.b = mg5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mg5 mg5Var = this.b;
        switch (b) {
            case 0:
                int width = mg5Var.getWidth();
                int height = mg5Var.getHeight();
                if (mg5Var.w && !mg5Var.y && width > 0 && height > 0 && !mg5Var.a.isEmpty() && mg5Var.F > 0.0f && mg5Var.b() && Math.abs(Math.log((width / height) / mg5Var.F)) > 0.06d) {
                    mg5Var.f(true);
                    break;
                }
                break;
            default:
                if (mg5Var.y) {
                    mg5Var.g();
                    mg5Var.post(new lg5(mg5Var, (byte) 0));
                    break;
                }
                break;
        }
    }
}
