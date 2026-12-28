// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class un7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wn7 b;

    public /* synthetic */ un7(wn7 wn7Var, byte b) {
        this.a = b;
        this.b = wn7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wn7 wn7Var = this.b;
        switch (b) {
            case 0:
                wn7Var.A();
                break;
            case 1:
                wn7Var.a();
                break;
            default:
                wn7Var.p(true);
                break;
        }
    }
}
