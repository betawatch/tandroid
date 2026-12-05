// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ov9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mc9 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ ov9(mc9 mc9Var, Exception exc, byte b) {
        this.a = b;
        this.b = mc9Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        mc9 mc9Var = this.b;
        switch (b) {
            case 0:
                ((yv9) mc9Var.b).h(exc);
                break;
            default:
                yv9 yv9Var = (yv9) mc9Var.b;
                yv9Var.m.a("recording segment interrupted in state=".concat(io9.A(yv9Var.b0)), exc);
                int i = yv9Var.b0;
                if (i != 3) {
                    if (i == 2) {
                        yv9Var.E = true;
                        break;
                    }
                } else {
                    yv9Var.q();
                    break;
                }
                break;
        }
    }
}
