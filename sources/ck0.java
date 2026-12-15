// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                i4e i4eVar = wk0Var.c;
                if (i4eVar == null) {
                    i4eVar = new tk0();
                    wk0Var.c = i4eVar;
                }
                i4eVar.b();
                break;
            default:
                lk0Var.m0.u = false;
                break;
        }
    }
}
