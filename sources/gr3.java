// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gr3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mr3 b;

    public /* synthetic */ gr3(mr3 mr3Var, byte b) {
        this.a = b;
        this.b = mr3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mr3 mr3Var = this.b;
        switch (b) {
            case 0:
                mr3Var.b();
                break;
            case 1:
                mr3Var.e = false;
                jr3 jr3Var = mr3Var.s;
                if (jr3Var != null) {
                    jr3Var.a(true);
                    mr3Var.s = null;
                }
                lr3 lr3Var = mr3Var.n;
                if (lr3Var != null) {
                    lr3Var.a();
                }
                mr3Var.c = false;
                mr3Var.d();
                break;
            default:
                if (mr3Var.c && mr3Var.r != null) {
                    mr3Var.n.b(R.raw.error, 3500, ue6.N0("VideoConvertFail"));
                    mr3Var.c = false;
                    mr3Var.d();
                    break;
                }
                break;
        }
    }
}
