// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gt9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jt9 b;

    public /* synthetic */ gt9(jt9 jt9Var, byte b) {
        this.a = b;
        this.b = jt9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jt9 jt9Var = this.b;
        switch (b) {
            case 0:
                jt9Var.c();
                break;
            default:
                jt9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(q53.h).setDuration(280L).start();
                jt9Var.c = System.currentTimeMillis();
                jt9Var.invalidate();
                try {
                    jt9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                gl.e3(jt9Var.h, 59500L);
                break;
        }
    }
}
