// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ps3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qs3 b;

    public /* synthetic */ ps3(qs3 qs3Var, byte b) {
        this.a = b;
        this.b = qs3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qs3 qs3Var = this.b;
        switch (b) {
            case 0:
                if (qs3Var.O > 0) {
                    qs3Var.dualToggleShape();
                    try {
                        qs3Var.performHapticFeedback(0, 1);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                qs3Var.focusToPoint((int) qs3Var.M, (int) qs3Var.N);
                break;
        }
    }
}
