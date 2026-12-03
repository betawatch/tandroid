// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class cj8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ej8 b;

    public /* synthetic */ cj8(ej8 ej8Var, byte b) {
        this.a = b;
        this.b = ej8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ej8 ej8Var = this.b;
        switch (b) {
            case 0:
                ej8Var.d.a(false);
                break;
            default:
                Runnable runnable = ej8Var.I;
                ej8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = ej8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
