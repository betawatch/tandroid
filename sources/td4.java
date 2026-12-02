// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
