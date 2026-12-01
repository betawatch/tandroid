// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
