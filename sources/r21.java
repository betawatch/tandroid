// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class r21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h31 b;

    public /* synthetic */ r21(h31 h31Var, byte b) {
        this.a = b;
        this.b = h31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h31 h31Var = this.b;
        switch (b) {
            case 0:
                h31Var.onExitTransitionStart();
                break;
            case 1:
                h31Var.onEnterTransitionStart();
                break;
            default:
                try {
                    h31Var.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
