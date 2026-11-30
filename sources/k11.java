// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k11 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a21 b;

    public /* synthetic */ k11(a21 a21Var, byte b) {
        this.a = b;
        this.b = a21Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a21 a21Var = this.b;
        switch (b) {
            case 0:
                a21Var.onExitTransitionStart();
                break;
            case 1:
                a21Var.onEnterTransitionStart();
                break;
            default:
                try {
                    a21Var.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
