// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mhb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bjb b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ mhb(bjb bjbVar, boolean z, byte b) {
        this.a = b;
        this.b = bjbVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        bjb bjbVar = this.b;
        switch (b) {
            case 0:
                bjbVar.S = null;
                bjbVar.e = false;
                bjbVar.p(z);
                break;
            case 1:
                bjbVar.d(z);
                break;
            default:
                if (!z) {
                    bjbVar.K0.b(false, false);
                    break;
                }
                break;
        }
    }
}
