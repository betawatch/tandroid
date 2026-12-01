// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j4c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k4c b;

    public /* synthetic */ j4c(k4c k4cVar, byte b) {
        this.a = b;
        this.b = k4cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k4c k4cVar = this.b;
        switch (b) {
            case 0:
                k4cVar.F = null;
                if (k4cVar.G != -1) {
                    k4cVar.H.getNotificationCenter().j(k4cVar.G);
                    k4cVar.G = -1;
                    break;
                }
                break;
            default:
                k4cVar.F = null;
                if (k4cVar.G != -1) {
                    k4cVar.H.getNotificationCenter().j(k4cVar.G);
                    k4cVar.G = -1;
                    break;
                }
                break;
        }
    }
}
