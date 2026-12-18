// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pv3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vv3 b;

    public /* synthetic */ pv3(vv3 vv3Var, byte b) {
        this.a = b;
        this.b = vv3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vv3 vv3Var = this.b;
        switch (b) {
            case 0:
                vv3Var.b();
                break;
            case 1:
                vv3Var.e = false;
                sv3 sv3Var = vv3Var.s;
                if (sv3Var != null) {
                    sv3Var.a(true);
                    vv3Var.s = null;
                }
                uv3 uv3Var = vv3Var.n;
                if (uv3Var != null) {
                    uv3Var.a();
                }
                vv3Var.c = false;
                vv3Var.d();
                break;
            default:
                if (vv3Var.c && vv3Var.r != null) {
                    vv3Var.n.b(R.raw.error, 3500, on6.N0("VideoConvertFail"));
                    vv3Var.c = false;
                    vv3Var.d();
                    break;
                }
                break;
        }
    }
}
