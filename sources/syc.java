// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class syc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wyc b;

    public /* synthetic */ syc(wyc wycVar, byte b) {
        this.a = b;
        this.b = wycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wyc wycVar = this.b;
        switch (b) {
            case 0:
                wycVar.performClick();
                break;
            default:
                wycVar.h.invalidate();
                wycVar.n.invalidate();
                wycVar.e.invalidate();
                break;
        }
    }
}
