// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;
    public final /* synthetic */ fu9 c;
    public final /* synthetic */ String d;

    public /* synthetic */ pn1(ku1 ku1Var, fu9 fu9Var, String str, byte b) {
        this.a = b;
        this.b = ku1Var;
        this.c = fu9Var;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        fu9 fu9Var = this.c;
        ku1 ku1Var = this.b;
        switch (b) {
            case 0:
                fu9Var.dismiss();
                pm.g(str);
                d41.b0(ku1Var).i(md6.M0(2131745866, null)).j();
                break;
            case 1:
                ku1Var.getClass();
                fu9Var.dismiss();
                pm.g(str);
                d41.b0(ku1Var).i(md6.M0(2131742546, null)).j();
                break;
            case 2:
                fu9Var.dismiss();
                pm.g(str);
                d41.b0(ku1Var).i(md6.M0(2131752496, null)).j();
                break;
            default:
                fu9Var.dismiss();
                pm.g("@".concat(str));
                d41.b0(ku1Var).i(md6.M0(2131743016, null)).j();
                break;
        }
    }
}
