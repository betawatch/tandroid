// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oo8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ro8 b;

    public /* synthetic */ oo8(ro8 ro8Var, byte b) {
        this.a = b;
        this.b = ro8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ro8 ro8Var = this.b;
        switch (b) {
            case 0:
                ro8Var.a(true);
                break;
            default:
                ro8Var.d();
                break;
        }
    }
}
