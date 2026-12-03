// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class ki0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mi0 b;

    public /* synthetic */ ki0(mi0 mi0Var, byte b) {
        this.a = b;
        this.b = mi0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mi0 mi0Var = this.b;
        switch (b) {
            case 0:
                mi0Var.a(null, false);
                break;
            default:
                mi0Var.b(true);
                break;
        }
    }
}
