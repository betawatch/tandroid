// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class m21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c31 b;

    public /* synthetic */ m21(c31 c31Var, byte b) {
        this.a = b;
        this.b = c31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c31 c31Var = this.b;
        switch (b) {
            case 0:
                c31Var.onExitTransitionStart();
                break;
            case 1:
                c31Var.onEnterTransitionStart();
                break;
            default:
                try {
                    c31Var.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
