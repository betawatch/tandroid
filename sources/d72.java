// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class d72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k72 b;

    public /* synthetic */ d72(k72 k72Var, byte b) {
        this.a = b;
        this.b = k72Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k72 k72Var = this.b;
        switch (b) {
            case 0:
                k72 k72Var2 = this.b;
                k72Var2.W(true, 2147483646, 0, 0L, false);
                h77 h77Var = k72Var2.o0;
                if (h77Var != null) {
                    h77Var.f(false);
                    k72Var2.o0 = null;
                    break;
                }
                break;
            case 1:
                k72 k72Var3 = this.b;
                k72Var3.W(false, 0, 0, 0L, false);
                h77 h77Var2 = k72Var3.o0;
                if (h77Var2 != null) {
                    h77Var2.f(true);
                    k72Var3.o0 = null;
                    break;
                }
                break;
            case 2:
                if (!yhf.h(k72Var.M).p()) {
                    new gn8(k72Var.d.n1, k72Var.getContext(), k72Var.M, 43, true).show();
                    break;
                }
                break;
            case 3:
                if (k72Var.d0 && k72Var.f0 == null && k72Var.g0 == 0) {
                    k72Var.q0();
                    break;
                }
                break;
            case 4:
                si9 si9Var = k72Var.O;
                if (si9Var != null) {
                    si9Var.setSendEnabled(k72Var.N.R3());
                    break;
                }
                break;
            default:
                k72Var.y0();
                break;
        }
    }
}
