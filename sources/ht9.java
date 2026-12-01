// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
