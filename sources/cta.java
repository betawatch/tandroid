// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cta implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eta b;

    public /* synthetic */ cta(eta etaVar, byte b) {
        this.a = b;
        this.b = etaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eta etaVar = this.b;
        switch (b) {
            case 0:
                etaVar.W0 = false;
                if (!etaVar.Z0 && etaVar.X0) {
                    etaVar.y(true);
                    break;
                }
                break;
            case 1:
                etaVar.W0 = false;
                break;
            case 2:
                etaVar.Z0 = false;
                if (!etaVar.W0 && etaVar.X0) {
                    etaVar.y(true);
                    break;
                }
                break;
            default:
                etaVar.Z0 = false;
                break;
        }
    }
}
