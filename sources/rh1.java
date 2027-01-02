// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh1 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mi1 b;

    public /* synthetic */ rh1(mi1 mi1Var, byte b) {
        this.a = b;
        this.b = mi1Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        mi1 mi1Var = this.b;
        switch (b) {
            case 0:
                mi1Var.f1((ph1) obj);
                break;
            case 1:
                mi1Var.l1((usd) obj);
                break;
            default:
                mbd mbdVar = (mbd) obj;
                mi1Var.I = mbdVar;
                mi1Var.J = mbdVar;
                mi1Var.K = mbdVar;
                mi1Var.m1(false);
                mi1Var.p1(false);
                pm.i3(new sh1(mi1Var, (byte) 0), 350L);
                break;
        }
    }
}
