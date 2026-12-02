// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh6 implements ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xk6 b;

    public /* synthetic */ rh6(xk6 xk6Var, byte b) {
        this.a = b;
        this.b = xk6Var;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        xk6 xk6Var = this.b;
        switch (b) {
            case 0:
                xk6Var.b[xk6Var.a].e();
                xk6Var.y1(true, true);
                break;
            default:
                xk6Var.m0 = true;
                if (xk6Var.a != 0) {
                    xk6Var.J1(0, true, null, true);
                    break;
                }
                break;
        }
    }
}
