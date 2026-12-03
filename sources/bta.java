// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bta implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dta b;

    public /* synthetic */ bta(dta dtaVar, byte b) {
        this.a = b;
        this.b = dtaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dta dtaVar = this.b;
        switch (b) {
            case 0:
                dtaVar.W0 = false;
                if (!dtaVar.Z0 && dtaVar.X0) {
                    dtaVar.y(true);
                    break;
                }
                break;
            case 1:
                dtaVar.W0 = false;
                break;
            case 2:
                dtaVar.Z0 = false;
                if (!dtaVar.W0 && dtaVar.X0) {
                    dtaVar.y(true);
                    break;
                }
                break;
            default:
                dtaVar.Z0 = false;
                break;
        }
    }
}
