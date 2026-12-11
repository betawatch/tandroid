// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pva b;

    public /* synthetic */ nva(pva pvaVar, byte b) {
        this.a = b;
        this.b = pvaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pva pvaVar = this.b;
        switch (b) {
            case 0:
                pvaVar.W0 = false;
                if (!pvaVar.Z0 && pvaVar.X0) {
                    pvaVar.y(true);
                    break;
                }
                break;
            case 1:
                pvaVar.W0 = false;
                break;
            case 2:
                pvaVar.Z0 = false;
                if (!pvaVar.W0 && pvaVar.X0) {
                    pvaVar.y(true);
                    break;
                }
                break;
            default:
                pvaVar.Z0 = false;
                break;
        }
    }
}
