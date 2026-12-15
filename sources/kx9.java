// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nx9 b;

    public /* synthetic */ kx9(nx9 nx9Var, byte b) {
        this.a = b;
        this.b = nx9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nx9 nx9Var = this.b;
        switch (b) {
            case 0:
                nx9Var.c();
                break;
            default:
                nx9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(f73.h).setDuration(280L).start();
                nx9Var.c = System.currentTimeMillis();
                nx9Var.invalidate();
                try {
                    nx9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                bm.g3(nx9Var.h, 59500L);
                break;
        }
    }
}
