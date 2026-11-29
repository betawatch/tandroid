// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class ni0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pi0 b;

    public /* synthetic */ ni0(pi0 pi0Var, byte b) {
        this.a = b;
        this.b = pi0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pi0 pi0Var = this.b;
        switch (b) {
            case 0:
                pi0Var.a(null, false);
                break;
            default:
                pi0Var.b(true);
                break;
        }
    }
}
