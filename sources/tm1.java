// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tm1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ s67 d;

    public /* synthetic */ tm1(zv1 zv1Var, int i, s67 s67Var) {
        this.b = zv1Var;
        this.c = i;
        this.d = s67Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s67 s67Var = this.d;
        int i = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.D4 = null;
                s67Var.k.replies.read_max_id = i;
                break;
            default:
                d41.b0(zv1Var).c(nd6.M0(2131754481, null)).j();
                ye7.t1(i).n0(false);
                zv1Var.ab(s67Var);
                zv1Var.cb(s67Var);
                break;
        }
    }

    public /* synthetic */ tm1(zv1 zv1Var, s67 s67Var, int i) {
        this.b = zv1Var;
        this.d = s67Var;
        this.c = i;
    }
}
