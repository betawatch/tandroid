// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nla implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rma b;

    public /* synthetic */ nla(rma rmaVar, byte b) {
        this.a = b;
        this.b = rmaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rma rmaVar = this.b;
        switch (b) {
            case 0:
                rmaVar.u2 = true;
                iv4 iv4Var = rmaVar.s2;
                iv4Var.r.setText("");
                nm.J3(iv4Var.r);
                break;
            default:
                yt6 yt6Var = new yt6((byte) 22);
                if (!rmaVar.d) {
                    yt6Var.run();
                    break;
                } else {
                    iv4 iv4Var2 = rmaVar.s2;
                    if (iv4Var2 != null) {
                        nm.x1(iv4Var2.r);
                    }
                    nm.i3(yt6Var, 300L);
                    break;
                }
        }
    }
}
