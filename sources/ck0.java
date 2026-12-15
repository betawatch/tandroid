// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                u3e u3eVar = wk0Var.c;
                if (u3eVar == null) {
                    u3eVar = new tk0();
                    wk0Var.c = u3eVar;
                }
                u3eVar.b();
                break;
            default:
                lk0Var.m0.u = false;
                break;
        }
    }
}
