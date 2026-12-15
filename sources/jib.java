// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pib b;

    public /* synthetic */ jib(pib pibVar, byte b) {
        this.a = b;
        this.b = pibVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pib pibVar = this.b;
        switch (b) {
            case 0:
                pibVar.b();
                break;
            case 1:
                bm.f3(new jib(pibVar, (byte) 0));
                break;
            case 2:
                pibVar.dismiss();
                break;
            default:
                ip9 ip9Var = pibVar.I;
                if (ip9Var != null) {
                    ip9Var.a(null);
                    pibVar.I = null;
                }
                pibVar.dismiss();
                break;
        }
    }
}
