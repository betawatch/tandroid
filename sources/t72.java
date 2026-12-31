// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class t72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b82 b;

    public /* synthetic */ t72(b82 b82Var, byte b) {
        this.a = b;
        this.b = b82Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b82 b82Var = this.b;
        switch (b) {
            case 0:
                b82 b82Var2 = this.b;
                b82Var2.W(true, 2147483646, 0, 0L, false);
                w97 w97Var = b82Var2.o0;
                if (w97Var != null) {
                    w97Var.f(false);
                    b82Var2.o0 = null;
                    break;
                }
                break;
            case 1:
                b82 b82Var3 = this.b;
                b82Var3.W(false, 0, 0, 0L, false);
                w97 w97Var2 = b82Var3.o0;
                if (w97Var2 != null) {
                    w97Var2.f(true);
                    b82Var3.o0 = null;
                    break;
                }
                break;
            case 2:
                if (!zhf.h(b82Var.M).p()) {
                    new gq8(b82Var.d.n1, b82Var.getContext(), b82Var.M, 43, true).show();
                    break;
                }
                break;
            case 3:
                if (b82Var.d0 && b82Var.f0 == null && b82Var.g0 == 0) {
                    b82Var.p0();
                    break;
                }
                break;
            case 4:
                tm9 tm9Var = b82Var.O;
                if (tm9Var != null) {
                    tm9Var.setSendEnabled(b82Var.N.R3());
                    break;
                }
                break;
            default:
                b82Var.x0();
                break;
        }
    }
}
