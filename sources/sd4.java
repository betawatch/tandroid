// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class sd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zd4 b;
    public final /* synthetic */ yd4 c;

    public /* synthetic */ sd4(zd4 zd4Var, yd4 yd4Var, byte b) {
        this.a = b;
        this.b = zd4Var;
        this.c = yd4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yd4 yd4Var = this.c;
        zd4 zd4Var = this.b;
        switch (b) {
            case 0:
                zd4Var.k(yd4Var, null);
                yd4Var.f.freeResources();
                break;
            default:
                yd4Var.l = null;
                zd4Var.H0.remove(yd4Var);
                yd4Var.k = true;
                break;
        }
    }
}
