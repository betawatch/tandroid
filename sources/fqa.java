// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fqa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hqa b;

    public /* synthetic */ fqa(hqa hqaVar, byte b) {
        this.a = b;
        this.b = hqaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hqa hqaVar = this.b;
        switch (b) {
            case 0:
                hqaVar.W0 = false;
                if (!hqaVar.Z0 && hqaVar.X0) {
                    hqaVar.x(true);
                    break;
                }
                break;
            case 1:
                hqaVar.W0 = false;
                break;
            case 2:
                hqaVar.Z0 = false;
                if (!hqaVar.W0 && hqaVar.X0) {
                    hqaVar.x(true);
                    break;
                }
                break;
            default:
                hqaVar.Z0 = false;
                break;
        }
    }
}
