// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wb7 b;

    public /* synthetic */ nb7(wb7 wb7Var, byte b) {
        this.a = b;
        this.b = wb7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wb7 wb7Var = this.b;
        switch (b) {
            case 0:
                boolean z = wb7Var.d0.d.r;
                cv cvVar = wb7Var.f;
                if (!z) {
                    cvVar.C0(cvVar.computeVerticalScrollRange() - (cvVar.computeVerticalScrollExtent() + cvVar.computeVerticalScrollOffset()), rv7.Y3, cd2.V);
                    break;
                } else {
                    cvVar.C0(-cvVar.computeVerticalScrollOffset(), rv7.Y3, cd2.V);
                    break;
                }
            default:
                wb7Var.g(true, false);
                break;
        }
    }
}
