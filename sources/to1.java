// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class to1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ wx1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ qh7 d;

    public /* synthetic */ to1(wx1 wx1Var, int i, qh7 qh7Var) {
        this.b = wx1Var;
        this.c = i;
        this.d = qh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qh7 qh7Var = this.d;
        int i = this.c;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                wx1Var.H4 = null;
                qh7Var.k.replies.read_max_id = i;
                break;
            default:
                b61.b0(wx1Var).c(uo6.M0(2131754481, null)).j();
                cq7.w1(i).o0(false);
                wx1Var.ib(qh7Var);
                wx1Var.kb(qh7Var);
                break;
        }
    }

    public /* synthetic */ to1(wx1 wx1Var, qh7 qh7Var, int i) {
        this.b = wx1Var;
        this.d = qh7Var;
        this.c = i;
    }
}
