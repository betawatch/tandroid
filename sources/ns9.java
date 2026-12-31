// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class ns9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qs9 b;

    public /* synthetic */ ns9(qs9 qs9Var, byte b) {
        this.a = b;
        this.b = qs9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qs9 qs9Var = this.b;
        switch (b) {
            case 0:
                qs9Var.c();
                break;
            default:
                qs9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(t43.h).setDuration(280L).start();
                qs9Var.c = System.currentTimeMillis();
                qs9Var.invalidate();
                try {
                    qs9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                pm.i3(qs9Var.h, 59500L);
                break;
        }
    }
}
