// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class ku3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mu3 b;
    public final /* synthetic */ nu3 c;

    public /* synthetic */ ku3(mu3 mu3Var, nu3 nu3Var, byte b) {
        this.a = b;
        this.b = mu3Var;
        this.c = nu3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nu3 nu3Var = this.c;
        mu3 mu3Var = this.b;
        switch (b) {
            case 0:
                nu3Var.I(mu3Var.a, mu3Var.b);
                break;
            default:
                nu3Var.y(mu3Var.a, mu3Var.b);
                break;
        }
    }
}
