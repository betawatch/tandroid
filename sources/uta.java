// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uta implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bua b;

    public /* synthetic */ uta(bua buaVar, byte b) {
        this.a = b;
        this.b = buaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bua buaVar = this.b;
        switch (b) {
            case 0:
                buaVar.F();
                break;
            default:
                buaVar.X();
                break;
        }
    }
}
