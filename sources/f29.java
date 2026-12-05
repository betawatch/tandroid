// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class f29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j29 b;

    public /* synthetic */ f29(j29 j29Var, byte b) {
        this.a = b;
        this.b = j29Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j29 j29Var = this.b;
        switch (b) {
            case 0:
                if (!j29Var.T && !j29Var.S) {
                    j29Var.a(1.0f);
                    break;
                }
                break;
            default:
                if (!j29Var.T && !j29Var.S) {
                    sl0.d(j29Var.F, j29Var.h);
                    j29Var.G.d();
                    czc czcVar = j29Var.r;
                    f29 f29Var = new f29(j29Var, (byte) 0);
                    wyc wycVar = czcVar.E;
                    if (wycVar == null) {
                        f29Var.run();
                        break;
                    } else if (wycVar.b == null) {
                        wycVar.d = f29Var;
                        break;
                    } else {
                        f29Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
