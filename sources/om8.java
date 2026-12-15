// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class om8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qm8 b;

    public /* synthetic */ om8(qm8 qm8Var, byte b) {
        this.a = b;
        this.b = qm8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qm8 qm8Var = this.b;
        switch (b) {
            case 0:
                qm8Var.d.a(false);
                break;
            default:
                Runnable runnable = qm8Var.I;
                qm8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = qm8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
