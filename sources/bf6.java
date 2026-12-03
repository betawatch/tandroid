// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class bf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ow5 b;
    public final /* synthetic */ kf6 c;

    public /* synthetic */ bf6(ow5 ow5Var, kf6 kf6Var, byte b) {
        this.a = b;
        this.b = ow5Var;
        this.c = kf6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kf6 kf6Var = this.c;
        ow5 ow5Var = this.b;
        switch (b) {
            case 0:
                ow5Var.run();
                kf6Var.a();
                break;
            default:
                ow5Var.run();
                kf6Var.a();
                break;
        }
    }
}
