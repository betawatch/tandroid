// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class afb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yfb b;

    public /* synthetic */ afb(yfb yfbVar, byte b) {
        this.a = b;
        this.b = yfbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yfb yfbVar = this.b;
        switch (b) {
            case 0:
                yfbVar.s = true;
                yfbVar.l.edit().putBoolean("read_loaded", true).apply();
                break;
            case 1:
            default:
                yfbVar.R = false;
                yfbVar.S = null;
                break;
        }
    }
}
