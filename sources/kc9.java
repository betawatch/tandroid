// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class kc9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qc9 b;

    public /* synthetic */ kc9(qc9 qc9Var, byte b) {
        this.a = b;
        this.b = qc9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qc9 qc9Var = this.b;
        switch (b) {
            case 0:
                qc9Var.h0 = true;
                break;
            case 1:
                qc9Var.w();
                break;
            default:
                if (!qc9Var.n0) {
                    n67 n67Var = qc9Var.M;
                    n67Var.getClass();
                    n67Var.c0(qc9Var);
                    break;
                }
                break;
        }
    }
}
