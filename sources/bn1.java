// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class bn1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ k97 d;

    public /* synthetic */ bn1(gw1 gw1Var, int i, k97 k97Var) {
        this.b = gw1Var;
        this.c = i;
        this.d = k97Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k97 k97Var = this.d;
        int i = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.D4 = null;
                k97Var.k.replies.read_max_id = i;
                break;
            default:
                h41.b0(gw1Var).c(fg6.M0(2131754481, null)).j();
                qh7.s1(i).n0(false);
                gw1Var.ab(k97Var);
                gw1Var.cb(k97Var);
                break;
        }
    }

    public /* synthetic */ bn1(gw1 gw1Var, k97 k97Var, int i) {
        this.b = gw1Var;
        this.d = k97Var;
        this.c = i;
    }
}
