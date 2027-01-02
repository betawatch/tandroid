// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pd2 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ be2 b;

    public /* synthetic */ pd2(be2 be2Var, byte b) {
        this.a = b;
        this.b = be2Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        be2 be2Var = this.b;
        switch (b) {
            case 0:
                be2Var.X1 = (usd) obj;
                be2Var.W1 = true;
                be2Var.Q0(true);
                be2Var.V1 = false;
                break;
            default:
                ph1 ph1Var = (ph1) obj;
                if (be2Var.getContext() != null) {
                    ku1 ku1Var = be2Var.t1;
                    u56 u56Var = new u56(22, be2Var.a, be2Var.K0, be2Var.getContext(), ku1Var);
                    u56Var.n1(ph1Var);
                    u56Var.m1(be2Var.X1, true);
                    u56Var.o1(be2Var.t1.a());
                    u56Var.K2 = new od2(be2Var, (byte) 2);
                    u56Var.show();
                    break;
                }
                break;
        }
    }
}
