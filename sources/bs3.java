// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bs3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hs3 b;

    public /* synthetic */ bs3(hs3 hs3Var, byte b) {
        this.a = b;
        this.b = hs3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hs3 hs3Var = this.b;
        switch (b) {
            case 0:
                hs3Var.b();
                break;
            case 1:
                hs3Var.e = false;
                es3 es3Var = hs3Var.s;
                if (es3Var != null) {
                    es3Var.a(true);
                    hs3Var.s = null;
                }
                gs3 gs3Var = hs3Var.n;
                if (gs3Var != null) {
                    gs3Var.a();
                }
                hs3Var.c = false;
                hs3Var.d();
                break;
            default:
                if (hs3Var.c && hs3Var.r != null) {
                    hs3Var.n.b(R.raw.error, 3500, qf6.N0("VideoConvertFail"));
                    hs3Var.c = false;
                    hs3Var.d();
                    break;
                }
                break;
        }
    }
}
