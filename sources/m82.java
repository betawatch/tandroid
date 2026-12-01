// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w82 b;

    public /* synthetic */ m82(w82 w82Var, byte b) {
        this.a = b;
        this.b = w82Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w82 w82Var = this.b;
        switch (b) {
            case 0:
                w82 w82Var2 = this.b;
                w82Var2.W(true, 2147483646, 0, 0L, false);
                z97 z97Var = w82Var2.l0;
                if (z97Var != null) {
                    z97Var.f(false);
                    w82Var2.l0 = null;
                    break;
                }
                break;
            case 1:
                w82 w82Var3 = this.b;
                w82Var3.W(false, 0, 0, 0L, false);
                z97 z97Var2 = w82Var3.l0;
                if (z97Var2 != null) {
                    z97Var2.f(true);
                    w82Var3.l0 = null;
                    break;
                }
                break;
            case 2:
                if (!dgc.h(w82Var.J).p()) {
                    new op8(w82Var.d.k1, w82Var.getContext(), w82Var.J, 43, true).show();
                    break;
                }
                break;
            case 3:
                if (w82Var.a0 && w82Var.c0 == null && w82Var.d0 == 0) {
                    w82Var.p0();
                    break;
                }
                break;
            case 4:
                nn9 nn9Var = w82Var.L;
                if (nn9Var != null) {
                    nn9Var.setSendEnabled(w82Var.K.O3());
                    break;
                }
                break;
            default:
                w82Var.x0();
                break;
        }
    }
}
