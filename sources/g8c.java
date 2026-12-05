// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g8c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x8c b;

    public /* synthetic */ g8c(x8c x8cVar, byte b) {
        this.a = b;
        this.b = x8cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x8c x8cVar = this.b;
        switch (b) {
            case 0:
                if (x8cVar.i()) {
                    x8cVar.j();
                    break;
                }
                break;
            default:
                n8c n8cVar = x8cVar.K;
                n8cVar.F1(true);
                l8c l8cVar = x8cVar.y;
                l8cVar.F1(true);
                x8cVar.N.a(true, true);
                pl.X3(l8cVar);
                pl.X3(n8cVar);
                break;
        }
    }
}
