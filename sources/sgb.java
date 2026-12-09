// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sgb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xgb b;

    public /* synthetic */ sgb(xgb xgbVar, byte b) {
        this.a = b;
        this.b = xgbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xgb xgbVar = this.b;
        switch (b) {
            case 0:
                xgbVar.b();
                break;
            case 1:
                bm.f3(new sgb(xgbVar, (byte) 0));
                break;
            case 2:
                xgbVar.dismiss();
                break;
            default:
                xx9 xx9Var = xgbVar.I;
                if (xx9Var != null) {
                    xx9Var.a(null);
                    xgbVar.I = null;
                }
                xgbVar.dismiss();
                break;
        }
    }
}
