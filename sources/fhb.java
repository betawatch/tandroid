// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class fhb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ shb b;
    public final /* synthetic */ lp3 c;

    public /* synthetic */ fhb(shb shbVar, lp3 lp3Var, byte b) {
        this.a = b;
        this.b = shbVar;
        this.c = lp3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable;
        byte b = this.a;
        lp3 lp3Var = this.c;
        shb shbVar = this.b;
        switch (b) {
            case 0:
                if (!shbVar.h) {
                    shbVar.f = lp3Var;
                    shbVar.a();
                    Runnable runnable2 = shbVar.e;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            default:
                if (lp3Var != null) {
                    shb.K = shbVar.b;
                    shb.L = lp3Var;
                }
                if (!shbVar.h) {
                    shbVar.f = lp3Var;
                    if (lp3Var != null && (runnable = shbVar.e) != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
