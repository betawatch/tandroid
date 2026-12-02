// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wk6 b;

    public /* synthetic */ lk6(wk6 wk6Var, byte b) {
        this.a = b;
        this.b = wk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wk6 wk6Var = this.b;
        switch (b) {
            case 0:
                tk6 tk6Var = wk6Var.a;
                xk6 xk6Var = wk6Var.h0;
                tk6 tk6Var2 = wk6Var.b;
                if (tk6Var2 != null) {
                    if (xk6Var.d0) {
                        tk6Var.clearFocus();
                        tk6Var2.clearFocus();
                    } else if (tk6Var.length() != 0) {
                        tk6Var2.requestFocus();
                        if (!wk6Var.U) {
                            tk6Var2.setSelection(tk6Var2.length());
                        }
                        xk6Var.M1(tk6Var2);
                    } else {
                        tk6Var.requestFocus();
                        xk6Var.M1(tk6Var);
                    }
                }
                if (xk6Var.G == 0) {
                    wk6Var.s();
                    break;
                }
                break;
            case 1:
                wk6Var.postDelayed(new lk6(wk6Var, (byte) 2), 200L);
                break;
            case 2:
                wk6Var.h(null);
                break;
            case 3:
                wk6Var.t(true);
                break;
            default:
                wk6Var.h0.M1(wk6Var.b);
                break;
        }
    }
}
