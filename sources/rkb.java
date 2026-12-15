// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rkb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xlb b;

    public /* synthetic */ rkb(xlb xlbVar, byte b) {
        this.a = b;
        this.b = xlbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xlb xlbVar = this.b;
        switch (b) {
            case 0:
                xlbVar.j0(false);
                xlbVar.f2 = null;
                break;
            default:
                xlbVar.T();
                break;
        }
    }
}
