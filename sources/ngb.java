// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                am.f3(new ngb(tgbVar, (byte) 0));
                break;
            case 2:
                tgbVar.dismiss();
                break;
            default:
                ox9 ox9Var = tgbVar.I;
                if (ox9Var != null) {
                    ox9Var.a(null);
                    tgbVar.I = null;
                }
                tgbVar.dismiss();
                break;
        }
    }
}
