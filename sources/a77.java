// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a77 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j77 b;

    public /* synthetic */ a77(j77 j77Var, byte b) {
        this.a = b;
        this.b = j77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j77 j77Var = this.b;
        switch (b) {
            case 0:
                j77Var.e();
                break;
            case 1:
                j77.k(j77Var.q, true, true);
                break;
            default:
                j77Var.e();
                break;
        }
    }
}
