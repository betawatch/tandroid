// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hm1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ov1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ z77 d;

    public /* synthetic */ hm1(ov1 ov1Var, int i, z77 z77Var) {
        this.b = ov1Var;
        this.c = i;
        this.d = z77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z77 z77Var = this.d;
        int i = this.c;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.D4 = null;
                z77Var.k.replies.read_max_id = i;
                break;
            default:
                p31.b0(ov1Var).c(ue6.M0(2131754481, null)).j();
                fg7.s1(i).n0(false);
                ov1Var.ab(z77Var);
                ov1Var.cb(z77Var);
                break;
        }
    }

    public /* synthetic */ hm1(ov1 ov1Var, z77 z77Var, int i) {
        this.b = ov1Var;
        this.d = z77Var;
        this.c = i;
    }
}
