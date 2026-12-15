// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ px9 b;

    public /* synthetic */ mx9(px9 px9Var, byte b) {
        this.a = b;
        this.b = px9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        px9 px9Var = this.b;
        switch (b) {
            case 0:
                px9Var.c();
                break;
            default:
                px9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(f73.h).setDuration(280L).start();
                px9Var.c = System.currentTimeMillis();
                px9Var.invalidate();
                try {
                    px9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                bm.g3(px9Var.h, 59500L);
                break;
        }
    }
}
