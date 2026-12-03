// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class td4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ae4 b;
    public final /* synthetic */ zd4 c;

    public /* synthetic */ td4(ae4 ae4Var, zd4 zd4Var, byte b) {
        this.a = b;
        this.b = ae4Var;
        this.c = zd4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zd4 zd4Var = this.c;
        ae4 ae4Var = this.b;
        switch (b) {
            case 0:
                ae4Var.k(zd4Var, null);
                zd4Var.f.freeResources();
                break;
            default:
                zd4Var.l = null;
                ae4Var.H0.remove(zd4Var);
                zd4Var.k = true;
                break;
        }
    }
}
