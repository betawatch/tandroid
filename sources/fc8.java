// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qc8 b;

    public /* synthetic */ fc8(qc8 qc8Var, byte b) {
        this.a = b;
        this.b = qc8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qc8 qc8Var = this.b;
        switch (b) {
            case 0:
                if (qc8Var.H) {
                    qc8Var.b.invalidate();
                    break;
                }
                break;
            case 1:
                qc8Var.h();
                break;
            default:
                int i = qc8.r0;
                qc8Var.h();
                break;
        }
    }
}
