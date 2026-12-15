// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                e4e e4eVar = wk0Var.c;
                if (e4eVar == null) {
                    e4eVar = new tk0();
                    wk0Var.c = e4eVar;
                }
                e4eVar.b();
                break;
            default:
                lk0Var.m0.u = false;
                break;
        }
    }
}
