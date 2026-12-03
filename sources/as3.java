// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class as3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gs3 b;

    public /* synthetic */ as3(gs3 gs3Var, byte b) {
        this.a = b;
        this.b = gs3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gs3 gs3Var = this.b;
        switch (b) {
            case 0:
                gs3Var.b();
                break;
            case 1:
                gs3Var.e = false;
                ds3 ds3Var = gs3Var.s;
                if (ds3Var != null) {
                    ds3Var.a(true);
                    gs3Var.s = null;
                }
                fs3 fs3Var = gs3Var.n;
                if (fs3Var != null) {
                    fs3Var.a();
                }
                gs3Var.c = false;
                gs3Var.d();
                break;
            default:
                if (gs3Var.c && gs3Var.r != null) {
                    gs3Var.n.b(R.raw.error, 3500, of6.N0("VideoConvertFail"));
                    gs3Var.c = false;
                    gs3Var.d();
                    break;
                }
                break;
        }
    }
}
