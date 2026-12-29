// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class ahb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uhb b;
    public final /* synthetic */ cl2 c;

    public /* synthetic */ ahb(uhb uhbVar, cl2 cl2Var, byte b) {
        this.a = b;
        this.b = uhbVar;
        this.c = cl2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable;
        byte b = this.a;
        cl2 cl2Var = this.c;
        uhb uhbVar = this.b;
        switch (b) {
            case 0:
                if (!uhbVar.i) {
                    uhbVar.f = cl2Var;
                    uhbVar.a();
                    Runnable runnable2 = uhbVar.e;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            default:
                if (cl2Var != null) {
                    uhb.T = uhbVar.b;
                    uhb.U = cl2Var;
                }
                if (!uhbVar.i) {
                    uhbVar.f = cl2Var;
                    if (cl2Var != null && (runnable = uhbVar.e) != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
