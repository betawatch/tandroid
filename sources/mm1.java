// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class mm1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ wu1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ z77 d;

    public /* synthetic */ mm1(wu1 wu1Var, int i, z77 z77Var) {
        this.b = wu1Var;
        this.c = i;
        this.d = z77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z77 z77Var = this.d;
        int i = this.c;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                wu1Var.H4 = null;
                z77Var.k.replies.read_max_id = i;
                break;
            default:
                j41.b0(wu1Var).c(rf6.M0(2131754481, null)).j();
                gg7.w1(i).o0(false);
                wu1Var.lb(z77Var);
                wu1Var.nb(z77Var);
                break;
        }
    }

    public /* synthetic */ mm1(wu1 wu1Var, z77 z77Var, int i) {
        this.b = wu1Var;
        this.d = z77Var;
        this.c = i;
    }
}
