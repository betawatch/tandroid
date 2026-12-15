// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cn1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ bb7 d;

    public /* synthetic */ cn1(gw1 gw1Var, int i, bb7 bb7Var) {
        this.b = gw1Var;
        this.c = i;
        this.d = bb7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bb7 bb7Var = this.d;
        int i = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.D4 = null;
                bb7Var.k.replies.read_max_id = i;
                break;
            default:
                m41.b0(gw1Var).c(ii6.M0(2131754481, null)).j();
                mj7.s1(i).n0(false);
                gw1Var.Xa(bb7Var);
                gw1Var.Za(bb7Var);
                break;
        }
    }

    public /* synthetic */ cn1(gw1 gw1Var, bb7 bb7Var, int i) {
        this.b = gw1Var;
        this.d = bb7Var;
        this.c = i;
    }
}
