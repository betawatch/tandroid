// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hz9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kz9 b;

    public /* synthetic */ hz9(kz9 kz9Var, byte b) {
        this.a = b;
        this.b = kz9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kz9 kz9Var = this.b;
        switch (b) {
            case 0:
                kz9Var.c();
                break;
            default:
                kz9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(a73.h).setDuration(280L).start();
                kz9Var.c = System.currentTimeMillis();
                kz9Var.invalidate();
                try {
                    kz9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                bm.h3(kz9Var.h, 59500L);
                break;
        }
    }
}
