// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kg6 implements fe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rj6 b;

    public /* synthetic */ kg6(rj6 rj6Var, byte b) {
        this.a = b;
        this.b = rj6Var;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        rj6 rj6Var = this.b;
        switch (b) {
            case 0:
                rj6Var.b[rj6Var.a].d();
                rj6Var.y1(true, true);
                break;
            default:
                rj6Var.m0 = true;
                if (rj6Var.a != 0) {
                    rj6Var.J1(0, true, null, true);
                    break;
                }
                break;
        }
    }
}
