// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ay0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wsa b;

    public /* synthetic */ ay0(wsa wsaVar, byte b) {
        this.a = b;
        this.b = wsaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wsa wsaVar = this.b;
        switch (b) {
            case 0:
                wsaVar.a(true);
                break;
            case 1:
                wsaVar.a(true);
                break;
            case 2:
                if (!wsaVar.I && wsaVar.W) {
                    wsaVar.c();
                    break;
                }
                break;
            default:
                wsaVar.a(true);
                break;
        }
    }
}
