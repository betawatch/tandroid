// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rn3 b;

    public /* synthetic */ nn3(rn3 rn3Var, byte b) {
        this.a = b;
        this.b = rn3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rn3 rn3Var = this.b;
        switch (b) {
            case 0:
                rn3Var.X(false);
                break;
            default:
                rn3Var.O(true);
                break;
        }
    }
}
