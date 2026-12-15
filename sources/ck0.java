// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                g4e g4eVar = wk0Var.c;
                if (g4eVar == null) {
                    g4eVar = new tk0();
                    wk0Var.c = g4eVar;
                }
                g4eVar.b();
                break;
            default:
                lk0Var.m0.u = false;
                break;
        }
    }
}
