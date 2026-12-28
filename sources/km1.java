// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class km1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om1 b;

    public /* synthetic */ km1(om1 om1Var, byte b) {
        this.a = b;
        this.b = om1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        om1 om1Var = this.b;
        switch (b) {
            case 0:
                lm1 lm1Var = om1Var.o0;
                if (lm1Var != null) {
                    lm1Var.z0(om1Var);
                    break;
                }
                break;
            default:
                om1Var.requestLayout();
                break;
        }
    }
}
