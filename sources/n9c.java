// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n9c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o9c b;

    public /* synthetic */ n9c(o9c o9cVar, byte b) {
        this.a = b;
        this.b = o9cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o9c o9cVar = this.b;
        switch (b) {
            case 0:
                o9cVar.F = null;
                if (o9cVar.G != -1) {
                    o9cVar.H.getNotificationCenter().j(o9cVar.G);
                    o9cVar.G = -1;
                    break;
                }
                break;
            default:
                o9cVar.F = null;
                if (o9cVar.G != -1) {
                    o9cVar.H.getNotificationCenter().j(o9cVar.G);
                    o9cVar.G = -1;
                    break;
                }
                break;
        }
    }
}
