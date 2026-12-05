// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s6c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t6c b;

    public /* synthetic */ s6c(t6c t6cVar, byte b) {
        this.a = b;
        this.b = t6cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t6c t6cVar = this.b;
        switch (b) {
            case 0:
                t6cVar.F = null;
                if (t6cVar.G != -1) {
                    t6cVar.H.getNotificationCenter().j(t6cVar.G);
                    t6cVar.G = -1;
                    break;
                }
                break;
            default:
                t6cVar.F = null;
                if (t6cVar.G != -1) {
                    t6cVar.H.getNotificationCenter().j(t6cVar.G);
                    t6cVar.G = -1;
                    break;
                }
                break;
        }
    }
}
