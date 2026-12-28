// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class en1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ xa7 d;

    public /* synthetic */ en1(yv1 yv1Var, int i, xa7 xa7Var) {
        this.b = yv1Var;
        this.c = i;
        this.d = xa7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xa7 xa7Var = this.d;
        int i = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.H4 = null;
                xa7Var.k.replies.read_max_id = i;
                break;
            default:
                u41.b0(yv1Var).c(ki6.M0(2131754481, null)).j();
                gj7.w1(i).o0(false);
                yv1Var.lb(xa7Var);
                yv1Var.nb(xa7Var);
                break;
        }
    }

    public /* synthetic */ en1(yv1 yv1Var, xa7 xa7Var, int i) {
        this.b = yv1Var;
        this.d = xa7Var;
        this.c = i;
    }
}
