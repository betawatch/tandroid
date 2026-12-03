// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class u31 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a31 b;

    public /* synthetic */ u31(a31 a31Var, byte b) {
        this.a = b;
        this.b = a31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a31 a31Var = this.b;
        switch (b) {
            case 0:
                a31Var.performHapticFeedback(3, 2);
                break;
            default:
                a31Var.performHapticFeedback(3, 2);
                break;
        }
    }
}
