// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ym3 b;

    public /* synthetic */ sm3(ym3 ym3Var, byte b) {
        this.a = b;
        this.b = ym3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ym3 ym3Var = this.b;
        switch (b) {
            case 0:
                for (nm3 nm3Var : ym3Var.S.f0) {
                    ((nb6) nm3Var.a.getLayoutManager()).u = false;
                }
                break;
            default:
                ym3Var.K();
                break;
        }
    }
}
