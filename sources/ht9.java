// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ht9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kt9 b;

    public /* synthetic */ ht9(kt9 kt9Var, byte b) {
        this.a = b;
        this.b = kt9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kt9 kt9Var = this.b;
        switch (b) {
            case 0:
                kt9Var.c();
                break;
            default:
                kt9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(q53.h).setDuration(280L).start();
                kt9Var.c = System.currentTimeMillis();
                kt9Var.invalidate();
                try {
                    kt9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                gl.e3(kt9Var.h, 59500L);
                break;
        }
    }
}
