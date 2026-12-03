// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fj7 b;

    public /* synthetic */ bf(fj7 fj7Var, byte b) {
        this.a = b;
        this.b = fj7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fj7 fj7Var = this.b;
        switch (b) {
            case 0:
                fj7Var.i(false);
                break;
            case 1:
                fj7Var.i(false);
                break;
            default:
                fj7Var.i(true);
                break;
        }
    }
}
