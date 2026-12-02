// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v11 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l21 b;

    public /* synthetic */ v11(l21 l21Var, byte b) {
        this.a = b;
        this.b = l21Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l21 l21Var = this.b;
        switch (b) {
            case 0:
                l21Var.onExitTransitionStart();
                break;
            case 1:
                l21Var.onEnterTransitionStart();
                break;
            default:
                try {
                    l21Var.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
