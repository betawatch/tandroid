// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xkc b;
    public final /* synthetic */ long c;

    public /* synthetic */ pf(xkc xkcVar, long j, byte b) {
        this.a = b;
        this.b = xkcVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        xkc xkcVar = this.b;
        switch (b) {
            case 0:
                xkcVar.a(Long.valueOf(j));
                break;
            default:
                xkcVar.a(Long.valueOf(j));
                break;
        }
    }
}
