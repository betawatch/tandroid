// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ozb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xzb b;

    public /* synthetic */ ozb(xzb xzbVar, byte b) {
        this.a = b;
        this.b = xzbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xzb xzbVar = this.b;
        switch (b) {
            case 0:
                vzb vzbVar = xzbVar.N;
                if (vzbVar != null) {
                    long j = vzbVar.a;
                    if (j > 0) {
                        xzbVar.I = j;
                        break;
                    }
                }
                break;
            case 1:
                rzb rzbVar = xzbVar.a;
                if (rzbVar != null) {
                    rzbVar.T1();
                    break;
                }
                break;
            default:
                rzb rzbVar2 = xzbVar.a;
                if (rzbVar2 != null) {
                    rzbVar2.V();
                    break;
                }
                break;
        }
    }
}
