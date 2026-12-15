// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cn1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ db7 d;

    public /* synthetic */ cn1(gw1 gw1Var, int i, db7 db7Var) {
        this.b = gw1Var;
        this.c = i;
        this.d = db7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        db7 db7Var = this.d;
        int i = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.D4 = null;
                db7Var.k.replies.read_max_id = i;
                break;
            default:
                m41.b0(gw1Var).c(ki6.M0(2131754481, null)).j();
                oj7.s1(i).n0(false);
                gw1Var.Xa(db7Var);
                gw1Var.Za(db7Var);
                break;
        }
    }

    public /* synthetic */ cn1(gw1 gw1Var, db7 db7Var, int i) {
        this.b = gw1Var;
        this.d = db7Var;
        this.c = i;
    }
}
