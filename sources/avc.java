// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class avc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ evc b;

    public /* synthetic */ avc(evc evcVar, byte b) {
        this.a = b;
        this.b = evcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        evc evcVar = this.b;
        switch (b) {
            case 0:
                evcVar.i();
                break;
            default:
                Runnable runnable = evcVar.d0;
                evcVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
