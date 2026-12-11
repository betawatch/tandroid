// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class gka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hka b;

    public /* synthetic */ gka(hka hkaVar, byte b) {
        this.a = b;
        this.b = hkaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hka hkaVar = this.b;
        switch (b) {
            case 0:
                if (hkaVar.x) {
                    hkaVar.d();
                    break;
                }
                break;
            default:
                hkaVar.invalidateSelf();
                break;
        }
    }
}
