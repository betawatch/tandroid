// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ghb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vhb b;
    public final /* synthetic */ lp3 c;

    public /* synthetic */ ghb(vhb vhbVar, lp3 lp3Var, byte b) {
        this.a = b;
        this.b = vhbVar;
        this.c = lp3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable;
        byte b = this.a;
        lp3 lp3Var = this.c;
        vhb vhbVar = this.b;
        switch (b) {
            case 0:
                if (!vhbVar.h) {
                    vhbVar.f = lp3Var;
                    vhbVar.a();
                    Runnable runnable2 = vhbVar.e;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            default:
                if (lp3Var != null) {
                    vhb.L = vhbVar.b;
                    vhb.M = lp3Var;
                }
                if (!vhbVar.h) {
                    vhbVar.f = lp3Var;
                    if (lp3Var != null && (runnable = vhbVar.e) != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
