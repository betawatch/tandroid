// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ww3 b;

    public /* synthetic */ qw3(ww3 ww3Var, byte b) {
        this.a = b;
        this.b = ww3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ww3 ww3Var = this.b;
        switch (b) {
            case 0:
                ww3Var.b();
                break;
            case 1:
                ww3Var.e = false;
                tw3 tw3Var = ww3Var.s;
                if (tw3Var != null) {
                    tw3Var.a(true);
                    ww3Var.s = null;
                }
                vw3 vw3Var = ww3Var.n;
                if (vw3Var != null) {
                    vw3Var.a();
                }
                ww3Var.c = false;
                ww3Var.d();
                break;
            default:
                if (ww3Var.c && ww3Var.r != null) {
                    ww3Var.n.b(R.raw.error, 3500, qo6.N0("VideoConvertFail"));
                    ww3Var.c = false;
                    ww3Var.d();
                    break;
                }
                break;
        }
    }
}
