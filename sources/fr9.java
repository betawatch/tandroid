// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ir9 b;

    public /* synthetic */ fr9(ir9 ir9Var, byte b) {
        this.a = b;
        this.b = ir9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ir9 ir9Var = this.b;
        switch (b) {
            case 0:
                ir9Var.c();
                break;
            default:
                ir9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(r53.h).setDuration(280L).start();
                ir9Var.c = System.currentTimeMillis();
                ir9Var.invalidate();
                try {
                    ir9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                hm.d3(ir9Var.h, 59500L);
                break;
        }
    }
}
