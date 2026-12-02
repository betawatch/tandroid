// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class um1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ t87 d;

    public /* synthetic */ um1(bw1 bw1Var, int i, t87 t87Var) {
        this.b = bw1Var;
        this.c = i;
        this.d = t87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t87 t87Var = this.d;
        int i = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.D4 = null;
                t87Var.k.replies.read_max_id = i;
                break;
            default:
                b41.b0(bw1Var).c(pf6.M0(2131754481, null)).j();
                zg7.s1(i).n0(false);
                bw1Var.ab(t87Var);
                bw1Var.cb(t87Var);
                break;
        }
    }

    public /* synthetic */ um1(bw1 bw1Var, t87 t87Var, int i) {
        this.b = bw1Var;
        this.d = t87Var;
        this.c = i;
    }
}
