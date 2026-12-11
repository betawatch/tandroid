// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class n7c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o7c b;

    public /* synthetic */ n7c(o7c o7cVar, byte b) {
        this.a = b;
        this.b = o7cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o7c o7cVar = this.b;
        switch (b) {
            case 0:
                o7cVar.F = null;
                if (o7cVar.G != -1) {
                    o7cVar.H.getNotificationCenter().j(o7cVar.G);
                    o7cVar.G = -1;
                    break;
                }
                break;
            default:
                o7cVar.F = null;
                if (o7cVar.G != -1) {
                    o7cVar.H.getNotificationCenter().j(o7cVar.G);
                    o7cVar.G = -1;
                    break;
                }
                break;
        }
    }
}
