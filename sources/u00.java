// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u00 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e10 b;

    public /* synthetic */ u00(e10 e10Var, byte b) {
        this.a = b;
        this.b = e10Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e10 e10Var = this.b;
        switch (b) {
            case 0:
                e10Var.onBackPressed();
                break;
            default:
                e10Var.W0();
                break;
        }
    }
}
