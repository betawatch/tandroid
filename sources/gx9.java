// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jx9 b;

    public /* synthetic */ gx9(jx9 jx9Var, byte b) {
        this.a = b;
        this.b = jx9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jx9 jx9Var = this.b;
        switch (b) {
            case 0:
                jx9Var.c();
                break;
            default:
                jx9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(f73.h).setDuration(280L).start();
                jx9Var.c = System.currentTimeMillis();
                jx9Var.invalidate();
                try {
                    jx9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                bm.g3(jx9Var.h, 59500L);
                break;
        }
    }
}
