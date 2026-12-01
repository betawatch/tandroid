// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
