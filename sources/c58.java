// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y58 b;
    public final /* synthetic */ by9 c;

    public /* synthetic */ c58(y58 y58Var, by9 by9Var, byte b) {
        this.a = b;
        this.b = y58Var;
        this.c = by9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        by9 by9Var = this.c;
        y58 y58Var = this.b;
        switch (b) {
            case 0:
                y58Var.x0(by9Var, true);
                break;
            default:
                y58Var.v0(by9Var);
                break;
        }
    }
}
