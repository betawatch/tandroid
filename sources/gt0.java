// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gt0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kt0 b;

    public /* synthetic */ gt0(kt0 kt0Var, byte b) {
        this.a = b;
        this.b = kt0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kt0 kt0Var = this.b;
        switch (b) {
            case 0:
                kt0Var.t0();
                break;
            default:
                kt0Var.getSendMessagesHelper().q0(tfa.c("/start", kt0Var.a, null, null, null, false, null, null, null, true, 0, 0, null, false));
                break;
        }
    }
}
