// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r18 b;
    public final /* synthetic */ qca c;
    public final /* synthetic */ String d;

    public /* synthetic */ o18(r18 r18Var, qca qcaVar, String str, byte b) {
        this.a = b;
        this.b = r18Var;
        this.c = qcaVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        qca qcaVar = this.c;
        r18 r18Var = this.b;
        switch (b) {
            case 0:
                qcaVar.dismiss();
                cn.g(str);
                d61.b0(r18Var.a).i(xo6.M0(2131742642, null)).j();
                break;
            case 1:
                r18Var.getClass();
                qcaVar.dismiss();
                cn.g("@".concat(str));
                d61.b0(r18Var.a).i(xo6.M0(2131743111, null)).j();
                break;
            case 2:
                qcaVar.dismiss();
                cn.g(str);
                d61.b0(r18Var.a).i(xo6.M0(2131752496, null)).j();
                break;
            default:
                qcaVar.dismiss();
                cn.g(str);
                d61.b0(r18Var.a).i(xo6.M0(2131745896, null)).j();
                break;
        }
    }
}
