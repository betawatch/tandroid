// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class np1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx1 b;
    public final /* synthetic */ qca c;
    public final /* synthetic */ String d;

    public /* synthetic */ np1(yx1 yx1Var, qca qcaVar, String str, byte b) {
        this.a = b;
        this.b = yx1Var;
        this.c = qcaVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        qca qcaVar = this.c;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                qcaVar.dismiss();
                cn.g(str);
                d61.b0(yx1Var).i(xo6.M0(2131745896, null)).j();
                break;
            case 1:
                yx1Var.getClass();
                qcaVar.dismiss();
                cn.g(str);
                d61.b0(yx1Var).i(xo6.M0(2131742642, null)).j();
                break;
            case 2:
                qcaVar.dismiss();
                cn.g(str);
                d61.b0(yx1Var).i(xo6.M0(2131752496, null)).j();
                break;
            default:
                qcaVar.dismiss();
                cn.g("@".concat(str));
                d61.b0(yx1Var).i(xo6.M0(2131743111, null)).j();
                break;
        }
    }
}
