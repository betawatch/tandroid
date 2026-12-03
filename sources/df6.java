// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class df6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ of6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ df6(of6 of6Var, int i, byte b) {
        this.a = b;
        this.b = of6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        of6 of6Var = this.b;
        switch (b) {
            case 0:
                of6Var.P = false;
                of6Var.j(i);
                break;
            case 1:
                of6Var.P = false;
                of6Var.j(i);
                break;
            case 2:
                of6Var.Z0(i, null, true, null);
                break;
            default:
                of6Var.Z0(i, null, true, null);
                break;
        }
    }
}
