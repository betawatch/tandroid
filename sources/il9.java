// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class il9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nl9 b;

    public /* synthetic */ il9(nl9 nl9Var, byte b) {
        this.a = b;
        this.b = nl9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nl9 nl9Var = this.b;
        switch (b) {
            case 0:
                nl9Var.U0();
                break;
            default:
                nl9Var.g2.O(true);
                nm.i3(new il9(nl9Var, (byte) 0), 150L);
                break;
        }
    }
}
