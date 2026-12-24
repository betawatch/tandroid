// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a51 b;

    public /* synthetic */ k41(a51 a51Var, byte b) {
        this.a = b;
        this.b = a51Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a51 a51Var = this.b;
        switch (b) {
            case 0:
                a51Var.onExitTransitionStart();
                break;
            case 1:
                a51Var.onEnterTransitionStart();
                break;
            default:
                try {
                    a51Var.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
