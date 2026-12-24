// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class lu3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nu3 b;
    public final /* synthetic */ ou3 c;

    public /* synthetic */ lu3(nu3 nu3Var, ou3 ou3Var, byte b) {
        this.a = b;
        this.b = nu3Var;
        this.c = ou3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ou3 ou3Var = this.c;
        nu3 nu3Var = this.b;
        switch (b) {
            case 0:
                ou3Var.I(nu3Var.a, nu3Var.b);
                break;
            default:
                ou3Var.y(nu3Var.a, nu3Var.b);
                break;
        }
    }
}
