// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class et2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pt2 b;

    public /* synthetic */ et2(pt2 pt2Var, byte b) {
        this.a = b;
        this.b = pt2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pt2 pt2Var = this.b;
        switch (b) {
            case 0:
                pt2Var.k0();
                break;
            case 1:
                if (pt2Var.N) {
                    pt2Var.d.d.requestFocus();
                    pm.J3(pt2Var.d.d);
                    break;
                }
                break;
            default:
                pt2Var.presentFragment(ku1.ra(pt2Var.L), true);
                break;
        }
    }
}
