// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ho4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kvb b;

    public /* synthetic */ ho4(kvb kvbVar, byte b) {
        this.a = b;
        this.b = kvbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kvb kvbVar = this.b;
        switch (b) {
            case 0:
                rt7.e().k(rt7.y4, kvbVar, Boolean.TRUE, null, -1);
                break;
            default:
                kvbVar.r();
                break;
        }
    }
}
