// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class lib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bkb b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ lib(bkb bkbVar, boolean z, byte b) {
        this.a = b;
        this.b = bkbVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        bkb bkbVar = this.b;
        switch (b) {
            case 0:
                bkbVar.S = null;
                bkbVar.e = false;
                bkbVar.p(z);
                break;
            case 1:
                bkbVar.d(z);
                break;
            default:
                if (!z) {
                    bkbVar.K0.b(false, false);
                    break;
                }
                break;
        }
    }
}
