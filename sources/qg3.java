// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class qg3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg3 b;
    public final /* synthetic */ InterruptedException c;

    public /* synthetic */ qg3(wg3 wg3Var, InterruptedException interruptedException, byte b) {
        this.a = b;
        this.b = wg3Var;
        this.c = interruptedException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        InterruptedException interruptedException = this.c;
        wg3 wg3Var = this.b;
        switch (b) {
            case 0:
                wg3Var.h.d(laf.a(interruptedException, -9223372036854775807L));
                break;
            default:
                wg3Var.h.d(new laf(interruptedException));
                break;
        }
    }
}
