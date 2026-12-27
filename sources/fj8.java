// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fj8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qj8 b;

    public /* synthetic */ fj8(qj8 qj8Var, byte b) {
        this.a = b;
        this.b = qj8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qj8 qj8Var = this.b;
        switch (b) {
            case 0:
                if (qj8Var.K) {
                    qj8Var.b.invalidate();
                    break;
                }
                break;
            case 1:
                qj8Var.h();
                break;
            default:
                int i = qj8.u0;
                qj8Var.h();
                break;
        }
    }
}
