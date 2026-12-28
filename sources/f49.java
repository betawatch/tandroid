// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class f49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j49 b;

    public /* synthetic */ f49(j49 j49Var, byte b) {
        this.a = b;
        this.b = j49Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j49 j49Var = this.b;
        switch (b) {
            case 0:
                if (!j49Var.W && !j49Var.V) {
                    j49Var.a(1.0f);
                    break;
                }
                break;
            default:
                if (!j49Var.W && !j49Var.V) {
                    vm0.d(j49Var.I, j49Var.h);
                    j49Var.J.d();
                    oof oofVar = j49Var.r;
                    f49 f49Var = new f49(j49Var, (byte) 0);
                    iof iofVar = oofVar.H;
                    if (iofVar == null) {
                        f49Var.run();
                        break;
                    } else if (iofVar.b == null) {
                        iofVar.d = f49Var;
                        break;
                    } else {
                        f49Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
