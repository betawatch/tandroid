// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class dn1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ hw1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ca7 d;

    public /* synthetic */ dn1(hw1 hw1Var, int i, ca7 ca7Var) {
        this.b = hw1Var;
        this.c = i;
        this.d = ca7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ca7 ca7Var = this.d;
        int i = this.c;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                hw1Var.D4 = null;
                ca7Var.k.replies.read_max_id = i;
                break;
            default:
                m41.b0(hw1Var).c(jh6.M0(2131754481, null)).j();
                li7.s1(i).n0(false);
                hw1Var.bb(ca7Var);
                hw1Var.db(ca7Var);
                break;
        }
    }

    public /* synthetic */ dn1(hw1 hw1Var, ca7 ca7Var, int i) {
        this.b = hw1Var;
        this.d = ca7Var;
        this.c = i;
    }
}
