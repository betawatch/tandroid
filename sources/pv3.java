// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class pv3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qv3 b;

    public /* synthetic */ pv3(qv3 qv3Var, byte b) {
        this.a = b;
        this.b = qv3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qv3 qv3Var = this.b;
        switch (b) {
            case 0:
                if (qv3Var.O > 0) {
                    qv3Var.dualToggleShape();
                    try {
                        qv3Var.performHapticFeedback(0, 1);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                qv3Var.focusToPoint((int) qv3Var.M, (int) qv3Var.N);
                break;
        }
    }
}
