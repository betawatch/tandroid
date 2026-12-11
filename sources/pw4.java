// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pw4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qw4 b;

    public /* synthetic */ pw4(qw4 qw4Var, byte b) {
        this.a = b;
        this.b = qw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qw4 qw4Var = this.b;
        switch (b) {
            case 0:
                if (qw4Var.d.K == qw4Var) {
                    qw4Var.d.a0 = false;
                    qw4Var.d.b0 = null;
                    qw4Var.d.h();
                    break;
                }
                break;
            default:
                if (qw4Var.d.K == qw4Var && !qw4Var.b) {
                    qw4Var.d.a0 = true;
                    Runnable runnable = qw4Var.d.b0;
                    qw4Var.d.b0 = null;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
