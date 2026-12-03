// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pz b;

    public /* synthetic */ qp1(pz pzVar, byte b) {
        this.a = b;
        this.b = pzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pz pzVar = this.b;
        switch (b) {
            case 0:
                pl.G3(pzVar);
                break;
            default:
                dm8 dm8Var = (dm8) pzVar.g2;
                md2 md2Var = dm8Var.n;
                if (md2Var != null && md2Var.getDelegate() != null) {
                    dm8Var.n.getDelegate().l1(dm8Var.n, false);
                    break;
                }
                break;
        }
    }
}
