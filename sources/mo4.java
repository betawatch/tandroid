// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mo4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iwb b;

    public /* synthetic */ mo4(iwb iwbVar, byte b) {
        this.a = b;
        this.b = iwbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iwb iwbVar = this.b;
        switch (b) {
            case 0:
                ru7.e().k(ru7.y4, iwbVar, Boolean.TRUE, null, -1);
                break;
            default:
                iwbVar.r();
                break;
        }
    }
}
