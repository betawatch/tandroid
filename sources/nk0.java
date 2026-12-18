// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class nk0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wk0 b;

    public /* synthetic */ nk0(wk0 wk0Var, byte b) {
        this.a = b;
        this.b = wk0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wk0 wk0Var = this.b;
        switch (b) {
            case 0:
                hl0 hl0Var = wk0Var.p0;
                wee weeVar = hl0Var.c;
                if (weeVar == null) {
                    weeVar = new el0();
                    hl0Var.c = weeVar;
                }
                weeVar.b();
                break;
            default:
                wk0Var.p0.u = false;
                break;
        }
    }
}
