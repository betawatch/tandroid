// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class e68 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d78 b;

    public /* synthetic */ e68(d78 d78Var, byte b) {
        this.a = b;
        this.b = d78Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        d78 d78Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                lr1 lr1Var = d78Var.M;
                if (lr1Var != null) {
                    lr1Var.E(num.intValue());
                    break;
                }
                break;
            default:
                d78Var.r = false;
                d78Var.U.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    d78Var.I0();
                    d78Var.finishFragment();
                    d78Var.Q0();
                    break;
                }
                break;
        }
    }
}
