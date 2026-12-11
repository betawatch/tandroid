// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ era b;
    public final /* synthetic */ int c;

    public /* synthetic */ hna(era eraVar, int i, byte b) {
        this.a = b;
        this.b = eraVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        era eraVar = this.b;
        switch (b) {
            case 0:
                eraVar.Y0(i, eraVar.m1, eraVar.y1);
                break;
            case 1:
                eraVar.r1(i, false);
                break;
            case 2:
                eraVar.s1(i);
                break;
            case 3:
                eraVar.Z0(i, eraVar.m1, eraVar.y1);
                break;
            default:
                eraVar.s1(i);
                break;
        }
    }
}
