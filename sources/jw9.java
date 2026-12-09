// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mw9 b;

    public /* synthetic */ jw9(mw9 mw9Var, byte b) {
        this.a = b;
        this.b = mw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mw9 mw9Var = this.b;
        switch (b) {
            case 0:
                mw9Var.c();
                break;
            default:
                mw9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(t63.h).setDuration(280L).start();
                mw9Var.c = System.currentTimeMillis();
                mw9Var.invalidate();
                try {
                    mw9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                bm.g3(mw9Var.h, 59500L);
                break;
        }
    }
}
