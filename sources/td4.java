// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
