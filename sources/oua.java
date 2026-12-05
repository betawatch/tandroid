// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qua b;

    public /* synthetic */ oua(qua quaVar, byte b) {
        this.a = b;
        this.b = quaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qua quaVar = this.b;
        switch (b) {
            case 0:
                quaVar.W0 = false;
                if (!quaVar.Z0 && quaVar.X0) {
                    quaVar.y(true);
                    break;
                }
                break;
            case 1:
                quaVar.W0 = false;
                break;
            case 2:
                quaVar.Z0 = false;
                if (!quaVar.W0 && quaVar.X0) {
                    quaVar.y(true);
                    break;
                }
                break;
            default:
                quaVar.Z0 = false;
                break;
        }
    }
}
