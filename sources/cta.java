// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                    etaVar.x(true);
                    break;
                }
                break;
            case 1:
                etaVar.W0 = false;
                break;
            case 2:
                etaVar.Z0 = false;
                if (!etaVar.W0 && etaVar.X0) {
                    etaVar.x(true);
                    break;
                }
                break;
            default:
                etaVar.Z0 = false;
                break;
        }
    }
}
