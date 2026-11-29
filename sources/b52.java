// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b52 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i52 b;

    public /* synthetic */ b52(i52 i52Var, byte b) {
        this.a = b;
        this.b = i52Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 4;
        i52 i52Var = this.b;
        switch (b) {
            case 0:
                i52Var.Z();
                break;
            case 1:
                EditTextBoldCursor editTextBoldCursor = i52Var.T;
                if (!i52Var.L && !i52Var.O0 && !i52Var.b.J && i52Var.M0 && i52Var.U0 == null && editTextBoldCursor.hasFocus() && i52Var.isShown()) {
                    hm.E3(editTextBoldCursor);
                    break;
                }
                break;
            case 2:
                if (!i52Var.L && i52Var.M0 && i52Var.isShown()) {
                    i52Var.c0();
                    break;
                }
                break;
            case 3:
                if (!i52Var.L) {
                    float f = i52Var.n0;
                    if (f < 1.0f && i52Var.m0 == null) {
                        qsa qsaVar = new qsa(new bm4(f));
                        i52Var.m0 = qsaVar;
                        rsa rsaVar = new rsa(1.0f);
                        rsaVar.a(0.55f);
                        rsaVar.b(65.0f);
                        qsaVar.m = rsaVar;
                        i52Var.m0.f(0.001f);
                        i52Var.m0.b(new h20(i52Var, b2));
                        i52Var.m0.a(new hx0(i52Var, b2));
                        i52Var.m0.h();
                        break;
                    }
                }
                break;
            case 4:
                if (i52Var.M0 && !i52Var.L) {
                    i52Var.b0();
                    if (i52Var.N0) {
                        i52Var.c0();
                        break;
                    }
                }
                break;
            default:
                if (!i52Var.q0) {
                    i52Var.p0.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
