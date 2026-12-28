// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class u94 implements we6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ea4 b;

    public /* synthetic */ u94(ea4 ea4Var, byte b) {
        this.a = b;
        this.b = ea4Var;
    }

    @Override // we6
    public final void invoke(Object obj) {
        byte b = this.a;
        ea4 ea4Var = this.b;
        no8 no8Var = (no8) obj;
        switch (b) {
            case 2:
                no8Var.L(ea4Var.P);
                break;
            default:
                no8Var.D(ea4Var.R);
                break;
        }
    }
}
