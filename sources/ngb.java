// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ngb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tgb b;

    public /* synthetic */ ngb(tgb tgbVar, byte b) {
        this.a = b;
        this.b = tgbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tgb tgbVar = this.b;
        switch (b) {
            case 0:
                tgbVar.b();
                break;
            case 1:
                nm.h3(new ngb(tgbVar, (byte) 0));
                break;
            case 2:
                tgbVar.dismiss();
                break;
            default:
                mo9 mo9Var = tgbVar.L;
                if (mo9Var != null) {
                    mo9Var.a(null);
                    tgbVar.L = null;
                }
                tgbVar.dismiss();
                break;
        }
    }
}
