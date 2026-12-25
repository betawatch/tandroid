// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class hn5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ in5 b;

    public /* synthetic */ hn5(in5 in5Var, byte b) {
        this.a = b;
        this.b = in5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        in5 in5Var = this.b;
        switch (b) {
            case 0:
                int width = in5Var.getWidth();
                int height = in5Var.getHeight();
                if (in5Var.w && !in5Var.y && width > 0 && height > 0 && !in5Var.a.isEmpty() && in5Var.I > 0.0f && in5Var.b() && Math.abs(Math.log((width / height) / in5Var.I)) > 0.06d) {
                    in5Var.f(true);
                    break;
                }
                break;
            default:
                if (in5Var.y) {
                    in5Var.g();
                    in5Var.post(new hn5(in5Var, (byte) 0));
                    break;
                }
                break;
        }
    }
}
