// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p9c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q9c b;

    public /* synthetic */ p9c(q9c q9cVar, byte b) {
        this.a = b;
        this.b = q9cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q9c q9cVar = this.b;
        switch (b) {
            case 0:
                q9cVar.F = null;
                if (q9cVar.G != -1) {
                    q9cVar.H.getNotificationCenter().j(q9cVar.G);
                    q9cVar.G = -1;
                    break;
                }
                break;
            default:
                q9cVar.F = null;
                if (q9cVar.G != -1) {
                    q9cVar.H.getNotificationCenter().j(q9cVar.G);
                    q9cVar.G = -1;
                    break;
                }
                break;
        }
    }
}
