// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kx7 b;

    public /* synthetic */ gx7(kx7 kx7Var, byte b) {
        this.a = b;
        this.b = kx7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kx7 kx7Var = this.b;
        switch (b) {
            case 0:
                if (kx7Var.g2) {
                    kx7Var.g2 = false;
                    kx7Var.Y1.setLoading(false);
                    kx7Var.V0();
                    break;
                }
                break;
            case 1:
                if (!kx7Var.e2) {
                    kx7Var.e2 = true;
                    kx7Var.d2 = false;
                    kx7Var.c2 = false;
                    kx7Var.dismiss();
                    Runnable runnable = kx7Var.m2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!kx7Var.f2) {
                    kx7Var.f2 = true;
                    ea5 ea5Var = kx7Var.o2;
                    if (ea5Var != null) {
                        ea5Var.run();
                        break;
                    }
                }
                break;
            case 2:
                kx7Var.U0();
                break;
            default:
                kx7Var.dismiss();
                break;
        }
    }
}
