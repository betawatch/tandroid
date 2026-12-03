// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class on1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw1 b;
    public final /* synthetic */ wz9 c;
    public final /* synthetic */ String d;

    public /* synthetic */ on1(cw1 cw1Var, wz9 wz9Var, String str, byte b) {
        this.a = b;
        this.b = cw1Var;
        this.c = wz9Var;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        wz9 wz9Var = this.c;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                wz9Var.dismiss();
                pl.g(str);
                c41.b0(cw1Var).i(qf6.M0(2131746049, null)).j();
                break;
            case 1:
                cw1Var.getClass();
                wz9Var.dismiss();
                pl.g(str);
                c41.b0(cw1Var).i(qf6.M0(2131742835, null)).j();
                break;
            case 2:
                wz9Var.dismiss();
                pl.g("@".concat(str));
                c41.b0(cw1Var).i(qf6.M0(2131743303, null)).j();
                break;
            default:
                wz9Var.dismiss();
                pl.g(str);
                c41.b0(cw1Var).i(qf6.M0(2131752526, null)).j();
                break;
        }
    }
}
