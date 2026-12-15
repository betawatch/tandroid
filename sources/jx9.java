// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mx9 b;

    public /* synthetic */ jx9(mx9 mx9Var, byte b) {
        this.a = b;
        this.b = mx9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mx9 mx9Var = this.b;
        switch (b) {
            case 0:
                mx9Var.c();
                break;
            default:
                mx9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(f73.h).setDuration(280L).start();
                mx9Var.c = System.currentTimeMillis();
                mx9Var.invalidate();
                try {
                    mx9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                bm.g3(mx9Var.h, 59500L);
                break;
        }
    }
}
