// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l28 b;

    public /* synthetic */ i28(l28 l28Var, byte b) {
        this.a = b;
        this.b = l28Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l28 l28Var = this.b;
        switch (b) {
            case 0:
                l28Var.c = null;
                xt8 xt8Var = l28Var.a;
                if (xt8Var != null) {
                    xt8Var.Z();
                    break;
                }
                break;
            default:
                l28Var.b();
                break;
        }
    }
}
