// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class nd8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eib b;

    public /* synthetic */ nd8(eib eibVar, byte b) {
        this.a = b;
        this.b = eibVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eib eibVar = this.b;
        switch (b) {
            case 0:
                eibVar.dismiss();
                break;
            case 1:
                eibVar.dismiss();
                break;
            default:
                eibVar.onBackPressed();
                break;
        }
    }
}
