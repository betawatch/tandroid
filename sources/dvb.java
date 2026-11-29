// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dvb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mvb b;

    public /* synthetic */ dvb(mvb mvbVar, byte b) {
        this.a = b;
        this.b = mvbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mvb mvbVar = this.b;
        switch (b) {
            case 0:
                kvb kvbVar = mvbVar.N;
                if (kvbVar != null) {
                    long j = kvbVar.a;
                    if (j > 0) {
                        mvbVar.I = j;
                        break;
                    }
                }
                break;
            case 1:
                gvb gvbVar = mvbVar.a;
                if (gvbVar != null) {
                    gvbVar.S1();
                    break;
                }
                break;
            default:
                gvb gvbVar2 = mvbVar.a;
                if (gvbVar2 != null) {
                    gvbVar2.V();
                    break;
                }
                break;
        }
    }
}
