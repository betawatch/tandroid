// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class an5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bn5 b;

    public /* synthetic */ an5(bn5 bn5Var, byte b) {
        this.a = b;
        this.b = bn5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bn5 bn5Var = this.b;
        switch (b) {
            case 0:
                int width = bn5Var.getWidth();
                int height = bn5Var.getHeight();
                if (bn5Var.w && !bn5Var.y && width > 0 && height > 0 && !bn5Var.a.isEmpty() && bn5Var.I > 0.0f && bn5Var.b() && Math.abs(Math.log((width / height) / bn5Var.I)) > 0.06d) {
                    bn5Var.f(true);
                    break;
                }
                break;
            default:
                if (bn5Var.y) {
                    bn5Var.g();
                    bn5Var.post(new an5(bn5Var, (byte) 0));
                    break;
                }
                break;
        }
    }
}
