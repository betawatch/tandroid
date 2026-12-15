// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class um8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wm8 b;

    public /* synthetic */ um8(wm8 wm8Var, byte b) {
        this.a = b;
        this.b = wm8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wm8 wm8Var = this.b;
        switch (b) {
            case 0:
                wm8Var.d.a(false);
                break;
            default:
                Runnable runnable = wm8Var.I;
                wm8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = wm8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
