// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mc4 b;

    public /* synthetic */ hc4(mc4 mc4Var, byte b) {
        this.a = b;
        this.b = mc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        mc4 mc4Var = this.b;
        switch (b) {
            case 0:
                mc4Var.U = false;
                mc4Var.T = true;
                mc4Var.g();
                break;
            default:
                mc4Var.post(new hc4(mc4Var, b2));
                break;
        }
    }
}
