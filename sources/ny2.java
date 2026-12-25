// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ny2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zy2 b;

    public /* synthetic */ ny2(zy2 zy2Var, byte b) {
        this.a = b;
        this.b = zy2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zy2 zy2Var = this.b;
        switch (b) {
            case 0:
                zy2Var.l0();
                break;
            case 1:
                if (zy2Var.N) {
                    zy2Var.d.d.requestFocus();
                    cn.I3(zy2Var.d.d);
                    break;
                }
                break;
            default:
                zy2Var.presentFragment(wx1.oa(zy2Var.L), true);
                break;
        }
    }
}
