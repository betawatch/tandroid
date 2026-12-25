// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ii7 b;

    public /* synthetic */ hi7(ii7 ii7Var, byte b) {
        this.a = b;
        this.b = ii7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ii7 ii7Var = this.b;
        switch (b) {
            case 0:
                if (ii7Var.W != -1) {
                    v28.f(ii7Var.Y.g0.x).j(ii7Var.W);
                    ii7Var.W = -1;
                    break;
                }
                break;
            case 1:
                ii7Var.Y.i();
                break;
            default:
                if (ii7Var.W != -1) {
                    v28.f(ii7Var.Y.g0.x).j(ii7Var.W);
                    ii7Var.W = -1;
                    break;
                }
                break;
        }
    }
}
