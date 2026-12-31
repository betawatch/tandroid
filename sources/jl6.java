// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jl6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sl6 b;

    public /* synthetic */ jl6(sl6 sl6Var, byte b) {
        this.a = b;
        this.b = sl6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sl6 sl6Var = this.b;
        switch (b) {
            case 0:
                ql6 ql6Var = sl6Var.a;
                tl6 tl6Var = sl6Var.n0;
                ql6 ql6Var2 = sl6Var.b;
                if (ql6Var2 != null) {
                    if (tl6Var.g0) {
                        ql6Var.clearFocus();
                        ql6Var2.clearFocus();
                    } else if (ql6Var.length() != 0) {
                        ql6Var2.requestFocus();
                        if (!sl6Var.d0) {
                            ql6Var2.setSelection(ql6Var2.length());
                        }
                        tl6Var.d2(ql6Var2);
                    } else {
                        ql6Var.requestFocus();
                        tl6Var.d2(ql6Var);
                    }
                }
                if (tl6Var.J == 0) {
                    sl6Var.s();
                    break;
                }
                break;
            case 1:
                sl6Var.postDelayed(new jl6(sl6Var, (byte) 2), 200L);
                break;
            case 2:
                sl6Var.h(null);
                break;
            case 3:
                sl6Var.R = true;
                sl6Var.h(null);
                break;
            case 4:
                sl6Var.n0.d2(sl6Var.b);
                break;
            default:
                sl6Var.t(true);
                break;
        }
    }
}
