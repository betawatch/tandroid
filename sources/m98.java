// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m98 implements re {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q98 b;

    public /* synthetic */ m98(q98 q98Var, byte b) {
        this.a = b;
        this.b = q98Var;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        q98 q98Var = this.b;
        switch (b) {
            case 0:
                q98Var.c(true);
                q98Var.U.V1(null, 0, true);
                break;
            default:
                q98Var.c(true);
                q98Var.U.finishFragment();
                break;
        }
    }
}
