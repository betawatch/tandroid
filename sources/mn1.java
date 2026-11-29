// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ ex9 c;
    public final /* synthetic */ String d;

    public /* synthetic */ mn1(zv1 zv1Var, ex9 ex9Var, String str, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = ex9Var;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ex9 ex9Var = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                ex9Var.dismiss();
                hm.g(str);
                d41.b0(zv1Var).i(nd6.M0(2131746030, null)).j();
                break;
            case 1:
                zv1Var.getClass();
                ex9Var.dismiss();
                hm.g(str);
                d41.b0(zv1Var).i(nd6.M0(2131742820, null)).j();
                break;
            case 2:
                ex9Var.dismiss();
                hm.g(str);
                d41.b0(zv1Var).i(nd6.M0(2131752502, null)).j();
                break;
            default:
                ex9Var.dismiss();
                hm.g("@".concat(str));
                d41.b0(zv1Var).i(nd6.M0(2131743288, null)).j();
                break;
        }
    }
}
