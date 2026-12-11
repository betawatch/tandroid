// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ck0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lk0 b;

    public /* synthetic */ ck0(lk0 lk0Var, byte b) {
        this.a = b;
        this.b = lk0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lk0 lk0Var = this.b;
        switch (b) {
            case 0:
                wk0 wk0Var = lk0Var.m0;
                c2e c2eVar = wk0Var.c;
                if (c2eVar == null) {
                    c2eVar = new tk0();
                    wk0Var.c = c2eVar;
                }
                c2eVar.b();
                break;
            default:
                lk0Var.m0.u = false;
                break;
        }
    }
}
