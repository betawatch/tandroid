// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ds9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hs9 b;

    public /* synthetic */ ds9(hs9 hs9Var, byte b) {
        this.a = b;
        this.b = hs9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hs9 hs9Var = this.b;
        switch (b) {
            case 0:
                hs9Var.c();
                break;
            default:
                hs9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(v43.h).setDuration(280L).start();
                hs9Var.c = System.currentTimeMillis();
                hs9Var.invalidate();
                try {
                    hs9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                hl.e3(hs9Var.h, 59500L);
                break;
        }
    }
}
