// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ikb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xlb b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ ikb(xlb xlbVar, boolean z, byte b) {
        this.a = b;
        this.b = xlbVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        xlb xlbVar = this.b;
        switch (b) {
            case 0:
                xlbVar.S = null;
                xlbVar.e = false;
                xlbVar.p(z);
                break;
            case 1:
                xlbVar.d(z);
                break;
            default:
                if (!z) {
                    xlbVar.K0.b(false, false);
                    break;
                }
                break;
        }
    }
}
