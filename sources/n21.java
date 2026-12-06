// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class n21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d31 b;

    public /* synthetic */ n21(d31 d31Var, byte b) {
        this.a = b;
        this.b = d31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d31 d31Var = this.b;
        switch (b) {
            case 0:
                d31Var.onExitTransitionStart();
                break;
            case 1:
                d31Var.onEnterTransitionStart();
                break;
            default:
                try {
                    d31Var.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
