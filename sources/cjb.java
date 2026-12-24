// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cjb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wjb b;
    public final /* synthetic */ ue3 c;

    public /* synthetic */ cjb(wjb wjbVar, ue3 ue3Var, byte b) {
        this.a = b;
        this.b = wjbVar;
        this.c = ue3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable;
        byte b = this.a;
        ue3 ue3Var = this.c;
        wjb wjbVar = this.b;
        switch (b) {
            case 0:
                if (!wjbVar.i) {
                    wjbVar.f = ue3Var;
                    wjbVar.a();
                    Runnable runnable2 = wjbVar.e;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            default:
                if (ue3Var != null) {
                    wjb.M = wjbVar.b;
                    wjb.N = ue3Var;
                }
                if (!wjbVar.i) {
                    wjbVar.f = ue3Var;
                    if (ue3Var != null && (runnable = wjbVar.e) != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
