// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hm1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ov1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ a87 d;

    public /* synthetic */ hm1(ov1 ov1Var, int i, a87 a87Var) {
        this.b = ov1Var;
        this.c = i;
        this.d = a87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a87 a87Var = this.d;
        int i = this.c;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.D4 = null;
                a87Var.k.replies.read_max_id = i;
                break;
            default:
                p31.b0(ov1Var).c(ve6.M0(2131754481, null)).j();
                fg7.s1(i).n0(false);
                ov1Var.Za(a87Var);
                ov1Var.bb(a87Var);
                break;
        }
    }

    public /* synthetic */ hm1(ov1 ov1Var, a87 a87Var, int i) {
        this.b = ov1Var;
        this.d = a87Var;
        this.c = i;
    }
}
