// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fn1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ dc7 d;

    public /* synthetic */ fn1(yv1 yv1Var, int i, dc7 dc7Var) {
        this.b = yv1Var;
        this.c = i;
        this.d = dc7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dc7 dc7Var = this.d;
        int i = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.H4 = null;
                dc7Var.k.replies.read_max_id = i;
                break;
            default:
                v41.b0(yv1Var).c(fj6.M0(2131754481, null)).j();
                mk7.w1(i).o0(false);
                yv1Var.lb(dc7Var);
                yv1Var.nb(dc7Var);
                break;
        }
    }

    public /* synthetic */ fn1(yv1 yv1Var, dc7 dc7Var, int i) {
        this.b = yv1Var;
        this.d = dc7Var;
        this.c = i;
    }
}
