// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class kh1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lh1 b;

    public /* synthetic */ kh1(lh1 lh1Var, byte b) {
        this.a = b;
        this.b = lh1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lh1 lh1Var = this.b;
        switch (b) {
            case 0:
                c71 c71Var = lh1Var.a;
                if (c71Var != null) {
                    c71Var.d.requestFocus();
                    cn.I3(lh1Var.a.d);
                    break;
                }
                break;
            default:
                lh1Var.g0();
                break;
        }
    }
}
