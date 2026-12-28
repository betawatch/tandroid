// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g16 b;

    public /* synthetic */ dp1(g16 g16Var, byte b) {
        this.a = b;
        this.b = g16Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g16 g16Var = this.b;
        switch (b) {
            case 0:
                g16Var.s();
                break;
            case 1:
                g16Var.s();
                break;
            case 2:
                g16Var.I0 = false;
                Runnable runnable = g16Var.p;
                if (runnable != null) {
                    g16Var.p = null;
                    runnable.run();
                    break;
                }
                break;
            case 3:
                g16Var.s();
                break;
            case 4:
                z06 z06Var = g16Var.m;
                if (z06Var != null) {
                    nm.x1(z06Var.getContentView());
                    break;
                }
                break;
            case 5:
                z06 z06Var2 = g16Var.m;
                if (z06Var2 != null) {
                    nm.x1(z06Var2.getContentView());
                    break;
                }
                break;
            case 6:
                z06 z06Var3 = g16Var.m;
                if (z06Var3 != null) {
                    nm.x1(z06Var3.getContentView());
                    break;
                }
                break;
            case 7:
                g16Var.s();
                break;
            case 8:
                g16Var.s();
                break;
            default:
                g16Var.v();
                break;
        }
    }
}
