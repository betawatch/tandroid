// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ una b;

    public /* synthetic */ pma(una unaVar, byte b) {
        this.a = b;
        this.b = unaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        una unaVar = this.b;
        switch (b) {
            case 0:
                unaVar.r2 = true;
                pu4 pu4Var = unaVar.p2;
                pu4Var.r.setText("");
                bm.H3(pu4Var.r);
                break;
            default:
                ln6 ln6Var = new ln6((byte) 24);
                if (!unaVar.d) {
                    ln6Var.run();
                    break;
                } else {
                    pu4 pu4Var2 = unaVar.p2;
                    if (pu4Var2 != null) {
                        bm.w1(pu4Var2.r);
                    }
                    bm.g3(ln6Var, 300L);
                    break;
                }
        }
    }
}
