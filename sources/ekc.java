// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ekc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fkc b;

    public /* synthetic */ ekc(fkc fkcVar, byte b) {
        this.a = b;
        this.b = fkcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fkc fkcVar = this.b;
        switch (b) {
            case 0:
                fkcVar.F = null;
                if (fkcVar.G != -1) {
                    fkcVar.H.getNotificationCenter().j(fkcVar.G);
                    fkcVar.G = -1;
                    break;
                }
                break;
            default:
                fkcVar.F = null;
                if (fkcVar.G != -1) {
                    fkcVar.H.getNotificationCenter().j(fkcVar.G);
                    fkcVar.G = -1;
                    break;
                }
                break;
        }
    }
}
