// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t7c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u7c b;

    public /* synthetic */ t7c(u7c u7cVar, byte b) {
        this.a = b;
        this.b = u7cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u7c u7cVar = this.b;
        switch (b) {
            case 0:
                u7cVar.F = null;
                if (u7cVar.G != -1) {
                    u7cVar.H.getNotificationCenter().j(u7cVar.G);
                    u7cVar.G = -1;
                    break;
                }
                break;
            default:
                u7cVar.F = null;
                if (u7cVar.G != -1) {
                    u7cVar.H.getNotificationCenter().j(u7cVar.G);
                    u7cVar.G = -1;
                    break;
                }
                break;
        }
    }
}
