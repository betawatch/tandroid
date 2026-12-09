// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gn1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ kw1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ pa7 d;

    public /* synthetic */ gn1(kw1 kw1Var, int i, pa7 pa7Var) {
        this.b = kw1Var;
        this.c = i;
        this.d = pa7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pa7 pa7Var = this.d;
        int i = this.c;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                kw1Var.D4 = null;
                pa7Var.k.replies.read_max_id = i;
                break;
            default:
                m41.b0(kw1Var).c(kh6.M0(2131754481, null)).j();
                xi7.s1(i).n0(false);
                kw1Var.ab(pa7Var);
                kw1Var.cb(pa7Var);
                break;
        }
    }

    public /* synthetic */ gn1(kw1 kw1Var, pa7 pa7Var, int i) {
        this.b = kw1Var;
        this.d = pa7Var;
        this.c = i;
    }
}
