// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class bzc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ czc b;

    public /* synthetic */ bzc(czc czcVar, byte b) {
        this.a = b;
        this.b = czcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        czc czcVar = this.b;
        switch (b) {
            case 0:
                am.f3(new bzc(czcVar, (byte) 1));
                break;
            default:
                czcVar.a();
                break;
        }
    }
}
