// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u31 b;

    public /* synthetic */ o41(u31 u31Var, byte b) {
        this.a = b;
        this.b = u31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u31 u31Var = this.b;
        switch (b) {
            case 0:
                u31Var.performHapticFeedback(3, 2);
                break;
            default:
                u31Var.performHapticFeedback(3, 2);
                break;
        }
    }
}
