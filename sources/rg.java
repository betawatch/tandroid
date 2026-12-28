// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ol7 b;

    public /* synthetic */ rg(ol7 ol7Var, byte b) {
        this.a = b;
        this.b = ol7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ol7 ol7Var = this.b;
        switch (b) {
            case 0:
                ol7Var.n(false);
                break;
            case 1:
                ol7Var.n(false);
                break;
            default:
                ol7Var.n(true);
                break;
        }
    }
}
