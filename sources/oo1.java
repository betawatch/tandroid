// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oo1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ qx1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ hh7 d;

    public /* synthetic */ oo1(qx1 qx1Var, int i, hh7 hh7Var) {
        this.b = qx1Var;
        this.c = i;
        this.d = hh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hh7 hh7Var = this.d;
        int i = this.c;
        qx1 qx1Var = this.b;
        switch (b) {
            case 0:
                qx1Var.H4 = null;
                hh7Var.k.replies.read_max_id = i;
                break;
            default:
                w51.b0(qx1Var).c(oo6.M0(2131754481, null)).j();
                wp7.w1(i).o0(false);
                qx1Var.lb(hh7Var);
                qx1Var.nb(hh7Var);
                break;
        }
    }

    public /* synthetic */ oo1(qx1 qx1Var, hh7 hh7Var, int i) {
        this.b = qx1Var;
        this.d = hh7Var;
        this.c = i;
    }
}
