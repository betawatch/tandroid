// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x21 b;

    public /* synthetic */ h21(x21 x21Var, byte b) {
        this.a = b;
        this.b = x21Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x21 x21Var = this.b;
        switch (b) {
            case 0:
                x21Var.onExitTransitionStart();
                break;
            case 1:
                x21Var.onEnterTransitionStart();
                break;
            default:
                try {
                    x21Var.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
