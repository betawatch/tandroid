// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class lp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx1 b;
    public final /* synthetic */ qba c;
    public final /* synthetic */ String d;

    public /* synthetic */ lp1(wx1 wx1Var, qba qbaVar, String str, byte b) {
        this.a = b;
        this.b = wx1Var;
        this.c = qbaVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        qba qbaVar = this.c;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                qbaVar.dismiss();
                cn.g(str);
                b61.b0(wx1Var).i(uo6.M0(2131745899, null)).j();
                break;
            case 1:
                wx1Var.getClass();
                qbaVar.dismiss();
                cn.g(str);
                b61.b0(wx1Var).i(uo6.M0(2131742645, null)).j();
                break;
            case 2:
                qbaVar.dismiss();
                cn.g(str);
                b61.b0(wx1Var).i(uo6.M0(2131752496, null)).j();
                break;
            default:
                qbaVar.dismiss();
                cn.g("@".concat(str));
                b61.b0(wx1Var).i(uo6.M0(2131743114, null)).j();
                break;
        }
    }
}
