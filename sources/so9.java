// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class so9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yo9 b;

    public /* synthetic */ so9(yo9 yo9Var, byte b) {
        this.a = b;
        this.b = yo9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yo9 yo9Var = this.b;
        switch (b) {
            case 0:
                xr9 xr9Var = yo9Var.M2;
                if (xr9Var != null && yo9Var.g2 != null) {
                    yo9Var.N2 = true;
                    xr9Var.b().a.n(false);
                    try {
                        yo9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((kq9) yo9Var.g2).a(yo9Var, yo9Var.M2, true);
                    break;
                }
                break;
            case 1:
                yo9Var.L();
                break;
            default:
                yo9Var.Q();
                break;
        }
    }
}
