// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv2 b;

    public /* synthetic */ nv2(zv2 zv2Var, byte b) {
        this.a = b;
        this.b = zv2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zv2 zv2Var = this.b;
        switch (b) {
            case 0:
                zv2Var.e0();
                break;
            case 1:
                if (zv2Var.K) {
                    zv2Var.d.d.requestFocus();
                    pl.G3(zv2Var.d.d);
                    break;
                }
                break;
            default:
                zv2Var.presentFragment(cw1.ga(zv2Var.I), true);
                break;
        }
    }
}
