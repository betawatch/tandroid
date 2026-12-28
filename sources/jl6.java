// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jl6 implements re {
    public final /* synthetic */ byte a;
    public final /* synthetic */ po6 b;

    public /* synthetic */ jl6(po6 po6Var, byte b) {
        this.a = b;
        this.b = po6Var;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        po6 po6Var = this.b;
        switch (b) {
            case 0:
                po6Var.b[po6Var.a].e();
                po6Var.O1(true, true);
                break;
            default:
                po6Var.r0 = true;
                if (po6Var.a != 0) {
                    po6Var.a2(0, true, null, true);
                    break;
                }
                break;
        }
    }
}
