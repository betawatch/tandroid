// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class gc9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kc9 b;

    public /* synthetic */ gc9(kc9 kc9Var, byte b) {
        this.a = b;
        this.b = kc9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kc9 kc9Var = this.b;
        switch (b) {
            case 0:
                if (!kc9Var.W && !kc9Var.V) {
                    kc9Var.a(1.0f);
                    break;
                }
                break;
            default:
                if (!kc9Var.W && !kc9Var.V) {
                    un0.d(kc9Var.I, kc9Var.h);
                    kc9Var.J.d();
                    kdd kddVar = kc9Var.r;
                    gc9 gc9Var = new gc9(kc9Var, (byte) 0);
                    edd eddVar = kddVar.H;
                    if (eddVar == null) {
                        gc9Var.run();
                        break;
                    } else if (eddVar.b == null) {
                        eddVar.d = gc9Var;
                        break;
                    } else {
                        gc9Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
