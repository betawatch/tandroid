// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class apb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ppb b;
    public final /* synthetic */ re3 c;

    public /* synthetic */ apb(ppb ppbVar, re3 re3Var, byte b) {
        this.a = b;
        this.b = ppbVar;
        this.c = re3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable;
        byte b = this.a;
        re3 re3Var = this.c;
        ppb ppbVar = this.b;
        switch (b) {
            case 0:
                if (!ppbVar.h) {
                    ppbVar.f = re3Var;
                    ppbVar.a();
                    Runnable runnable2 = ppbVar.e;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            default:
                if (re3Var != null) {
                    ppb.L = ppbVar.b;
                    ppb.M = re3Var;
                }
                if (!ppbVar.h) {
                    ppbVar.f = re3Var;
                    if (re3Var != null && (runnable = ppbVar.e) != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
