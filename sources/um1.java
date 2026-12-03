// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class um1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ s87 d;

    public /* synthetic */ um1(bw1 bw1Var, int i, s87 s87Var) {
        this.b = bw1Var;
        this.c = i;
        this.d = s87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s87 s87Var = this.d;
        int i = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.D4 = null;
                s87Var.k.replies.read_max_id = i;
                break;
            default:
                b41.b0(bw1Var).c(of6.M0(2131754481, null)).j();
                yg7.s1(i).n0(false);
                bw1Var.ab(s87Var);
                bw1Var.cb(s87Var);
                break;
        }
    }

    public /* synthetic */ um1(bw1 bw1Var, s87 s87Var, int i) {
        this.b = bw1Var;
        this.d = s87Var;
        this.c = i;
    }
}
