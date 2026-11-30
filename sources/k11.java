// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
