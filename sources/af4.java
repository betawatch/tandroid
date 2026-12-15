// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class af4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hf4 b;
    public final /* synthetic */ gf4 c;

    public /* synthetic */ af4(hf4 hf4Var, gf4 gf4Var, byte b) {
        this.a = b;
        this.b = hf4Var;
        this.c = gf4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gf4 gf4Var = this.c;
        hf4 hf4Var = this.b;
        switch (b) {
            case 0:
                hf4Var.k(gf4Var, null);
                gf4Var.f.freeResources();
                break;
            default:
                gf4Var.l = null;
                hf4Var.H0.remove(gf4Var);
                gf4Var.k = true;
                break;
        }
    }
}
