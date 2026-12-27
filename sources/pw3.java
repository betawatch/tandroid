// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vw3 b;

    public /* synthetic */ pw3(vw3 vw3Var, byte b) {
        this.a = b;
        this.b = vw3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vw3 vw3Var = this.b;
        switch (b) {
            case 0:
                vw3Var.b();
                break;
            case 1:
                vw3Var.e = false;
                sw3 sw3Var = vw3Var.s;
                if (sw3Var != null) {
                    sw3Var.a(true);
                    vw3Var.s = null;
                }
                uw3 uw3Var = vw3Var.n;
                if (uw3Var != null) {
                    uw3Var.a();
                }
                vw3Var.c = false;
                vw3Var.d();
                break;
            default:
                if (vw3Var.c && vw3Var.r != null) {
                    vw3Var.n.b(R.raw.error, 3500, oo6.N0("VideoConvertFail"));
                    vw3Var.c = false;
                    vw3Var.d();
                    break;
                }
                break;
        }
    }
}
