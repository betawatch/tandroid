// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ju3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lu3 b;
    public final /* synthetic */ mu3 c;

    public /* synthetic */ ju3(lu3 lu3Var, mu3 mu3Var, byte b) {
        this.a = b;
        this.b = lu3Var;
        this.c = mu3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mu3 mu3Var = this.c;
        lu3 lu3Var = this.b;
        switch (b) {
            case 0:
                mu3Var.I(lu3Var.a, lu3Var.b);
                break;
            default:
                mu3Var.y(lu3Var.a, lu3Var.b);
                break;
        }
    }
}
