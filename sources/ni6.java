// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni6 implements nd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tl6 b;

    public /* synthetic */ ni6(tl6 tl6Var, byte b) {
        this.a = b;
        this.b = tl6Var;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        tl6 tl6Var = this.b;
        switch (b) {
            case 0:
                tl6Var.b[tl6Var.a].e();
                tl6Var.y1(true, true);
                break;
            default:
                tl6Var.m0 = true;
                if (tl6Var.a != 0) {
                    tl6Var.J1(0, true, null, true);
                    break;
                }
                break;
        }
    }
}
