// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jsa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lsa b;

    public /* synthetic */ jsa(lsa lsaVar, byte b) {
        this.a = b;
        this.b = lsaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lsa lsaVar = this.b;
        switch (b) {
            case 0:
                lsaVar.W0 = false;
                if (!lsaVar.Z0 && lsaVar.X0) {
                    lsaVar.x(true);
                    break;
                }
                break;
            case 1:
                lsaVar.W0 = false;
                break;
            case 2:
                lsaVar.Z0 = false;
                if (!lsaVar.W0 && lsaVar.X0) {
                    lsaVar.x(true);
                    break;
                }
                break;
            default:
                lsaVar.Z0 = false;
                break;
        }
    }
}
