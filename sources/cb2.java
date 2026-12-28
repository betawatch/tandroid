// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nb2 b;

    public /* synthetic */ cb2(nb2 nb2Var, byte b) {
        this.a = b;
        this.b = nb2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nb2 nb2Var = this.b;
        switch (b) {
            case 0:
                nb2Var.g0 = true;
                nb2Var.q0();
                break;
            case 1:
                nb2Var.b0 = nb2Var.getMessagesController().O0(Long.valueOf(nb2Var.d0));
                nb2Var.n0();
                break;
            case 2:
                nb2Var.p0(false);
                break;
            case 3:
                nb2Var.g0 = true;
                if (nb2Var.b.length() > 0) {
                    nb2Var.k0(nb2Var.b.getText().toString());
                }
                nb2Var.q0();
                break;
            case 4:
                nb2Var.n0();
                break;
            default:
                nb2Var.p0(true);
                break;
        }
    }
}
