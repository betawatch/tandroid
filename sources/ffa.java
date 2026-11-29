// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ffa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gfa b;

    public /* synthetic */ ffa(gfa gfaVar, byte b) {
        this.a = b;
        this.b = gfaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gfa gfaVar = this.b;
        switch (b) {
            case 0:
                if (gfaVar.x) {
                    gfaVar.d();
                    break;
                }
                break;
            default:
                gfaVar.invalidateSelf();
                break;
        }
    }
}
