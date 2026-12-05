// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fv9 b;

    public /* synthetic */ cv9(fv9 fv9Var, byte b) {
        this.a = b;
        this.b = fv9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fv9 fv9Var = this.b;
        switch (b) {
            case 0:
                fv9Var.c();
                break;
            default:
                fv9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(j63.h).setDuration(280L).start();
                fv9Var.c = System.currentTimeMillis();
                fv9Var.invalidate();
                try {
                    fv9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                pl.f3(fv9Var.h, 59500L);
                break;
        }
    }
}
