// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ap1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k00 b;

    public /* synthetic */ ap1(k00 k00Var, byte b) {
        this.a = b;
        this.b = k00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k00 k00Var = this.b;
        switch (b) {
            case 0:
                pm.J3(k00Var);
                break;
            default:
                nj8 nj8Var = (nj8) k00Var.j2;
                nb2 nb2Var = nj8Var.n;
                if (nb2Var != null && nb2Var.getDelegate() != null) {
                    nj8Var.n.getDelegate().U1(nj8Var.n, false);
                    break;
                }
                break;
        }
    }
}
