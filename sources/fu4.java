// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class fu4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mu4 b;

    public /* synthetic */ fu4(mu4 mu4Var, byte b) {
        this.a = b;
        this.b = mu4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mu4 mu4Var = this.b;
        switch (b) {
            case 0:
                mu4Var.t();
                if (mu4Var.b.g()) {
                    an.i3(this, 500L);
                    break;
                }
                break;
            default:
                if (!mu4Var.b.A()) {
                    mu4Var.y = false;
                    mu4Var.q(false);
                    mu4Var.A = false;
                    break;
                } else {
                    an.i3(this, 1500L);
                    break;
                }
        }
    }
}
