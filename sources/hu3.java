// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class hu3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iu3 b;

    public /* synthetic */ hu3(iu3 iu3Var, byte b) {
        this.a = b;
        this.b = iu3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iu3 iu3Var = this.b;
        switch (b) {
            case 0:
                if (iu3Var.L > 0) {
                    iu3Var.dualToggleShape();
                    try {
                        iu3Var.performHapticFeedback(0, 1);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                iu3Var.focusToPoint((int) iu3Var.J, (int) iu3Var.K);
                break;
        }
    }
}
