// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ky0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zta b;

    public /* synthetic */ ky0(zta ztaVar, byte b) {
        this.a = b;
        this.b = ztaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zta ztaVar = this.b;
        switch (b) {
            case 0:
                ztaVar.a(true);
                break;
            case 1:
                ztaVar.a(true);
                break;
            case 2:
                ztaVar.a(true);
                break;
            case 3:
                if (!ztaVar.I && ztaVar.W) {
                    ztaVar.c();
                    break;
                }
                break;
            default:
                ztaVar.a(true);
                break;
        }
    }
}
