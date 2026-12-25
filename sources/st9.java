// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class st9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xt9 b;

    public /* synthetic */ st9(xt9 xt9Var, byte b) {
        this.a = b;
        this.b = xt9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xt9 xt9Var = this.b;
        switch (b) {
            case 0:
                ot9 ot9Var = xt9Var.d;
                if (!ot9Var.l.isEmpty()) {
                    ot9Var.l.clear();
                    ot9Var.r();
                    break;
                }
                break;
            case 1:
                ot9 ot9Var2 = xt9Var.d;
                if (!ot9Var2.m.isEmpty()) {
                    ot9Var2.m.clear();
                    ot9Var2.r();
                    break;
                }
                break;
            case 2:
                ot9 ot9Var3 = xt9Var.d;
                if (!ot9Var3.n.isEmpty()) {
                    ot9Var3.n.clear();
                    ot9Var3.r();
                    break;
                }
                break;
            case 3:
                xt9Var.d.w(nt9.b);
                break;
            case 4:
                xt9Var.d.w(nt9.d);
                break;
            case 5:
                xt9Var.d.w(nt9.e);
                break;
            default:
                pe5 pe5Var = xt9Var.e;
                if (pe5Var != null && !pe5Var.g && !pe5Var.i) {
                    pe5Var.f();
                }
                tt9 tt9Var = xt9Var.h;
                if (tt9Var != null) {
                    tt9Var.run();
                    break;
                }
                break;
        }
    }
}
