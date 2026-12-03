// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ue5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ve5 b;

    public /* synthetic */ ue5(ve5 ve5Var, byte b) {
        this.a = b;
        this.b = ve5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ve5 ve5Var = this.b;
        switch (b) {
            case 0:
                int width = ve5Var.getWidth();
                int height = ve5Var.getHeight();
                if (ve5Var.w && !ve5Var.y && width > 0 && height > 0 && !ve5Var.a.isEmpty() && ve5Var.F > 0.0f && ve5Var.b() && Math.abs(Math.log((width / height) / ve5Var.F)) > 0.06d) {
                    ve5Var.f(true);
                    break;
                }
                break;
            default:
                if (ve5Var.y) {
                    ve5Var.g();
                    ve5Var.post(new ue5(ve5Var, (byte) 0));
                    break;
                }
                break;
        }
    }
}
