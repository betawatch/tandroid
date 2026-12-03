// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class lt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt3 b;
    public final /* synthetic */ ot3 c;

    public /* synthetic */ lt3(nt3 nt3Var, ot3 ot3Var, byte b) {
        this.a = b;
        this.b = nt3Var;
        this.c = ot3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ot3 ot3Var = this.c;
        nt3 nt3Var = this.b;
        switch (b) {
            case 0:
                ot3Var.I(nt3Var.a, nt3Var.b);
                break;
            default:
                ot3Var.y(nt3Var.a, nt3Var.b);
                break;
        }
    }
}
