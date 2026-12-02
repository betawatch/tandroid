// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e5c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f5c b;

    public /* synthetic */ e5c(f5c f5cVar, byte b) {
        this.a = b;
        this.b = f5cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f5c f5cVar = this.b;
        switch (b) {
            case 0:
                f5cVar.F = null;
                if (f5cVar.G != -1) {
                    f5cVar.H.getNotificationCenter().j(f5cVar.G);
                    f5cVar.G = -1;
                    break;
                }
                break;
            default:
                f5cVar.F = null;
                if (f5cVar.G != -1) {
                    f5cVar.H.getNotificationCenter().j(f5cVar.G);
                    f5cVar.G = -1;
                    break;
                }
                break;
        }
    }
}
