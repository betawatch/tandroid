// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fm1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ku1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ n57 d;

    public /* synthetic */ fm1(ku1 ku1Var, int i, n57 n57Var) {
        this.b = ku1Var;
        this.c = i;
        this.d = n57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n57 n57Var = this.d;
        int i = this.c;
        ku1 ku1Var = this.b;
        switch (b) {
            case 0:
                ku1Var.H4 = null;
                n57Var.k.replies.read_max_id = i;
                break;
            default:
                d41.b0(ku1Var).c(md6.M0(2131754481, null)).j();
                rd7.w1(i).o0(false);
                ku1Var.lb(n57Var);
                ku1Var.nb(n57Var);
                break;
        }
    }

    public /* synthetic */ fm1(ku1 ku1Var, n57 n57Var, int i) {
        this.b = ku1Var;
        this.d = n57Var;
        this.c = i;
    }
}
