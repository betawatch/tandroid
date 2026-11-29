// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class ss3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ us3 b;
    public final /* synthetic */ vs3 c;

    public /* synthetic */ ss3(us3 us3Var, vs3 vs3Var, byte b) {
        this.a = b;
        this.b = us3Var;
        this.c = vs3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vs3 vs3Var = this.c;
        us3 us3Var = this.b;
        switch (b) {
            case 0:
                vs3Var.I(us3Var.a, us3Var.b);
                break;
            default:
                vs3Var.y(us3Var.a, us3Var.b);
                break;
        }
    }
}
