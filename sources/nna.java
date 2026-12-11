// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ era b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ nna(era eraVar, boolean z, byte b) {
        this.a = b;
        this.b = eraVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        era eraVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    eraVar.p0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    eraVar.t0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
