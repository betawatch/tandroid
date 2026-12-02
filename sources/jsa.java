// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
