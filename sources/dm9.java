// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hn9 b;
    public final /* synthetic */ xk0 c;
    public final /* synthetic */ int d;

    public /* synthetic */ dm9(hn9 hn9Var, xk0 xk0Var, int i, byte b) {
        this.a = b;
        this.b = hn9Var;
        this.c = xk0Var;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View I1;
        byte b = this.a;
        int i = this.d;
        xk0 xk0Var = this.c;
        hn9 hn9Var = this.b;
        switch (b) {
            case 0:
                I1 = xk0Var != null ? hn9Var.I1(xk0Var) : null;
                if (I1 instanceof dr9) {
                    dr9 dr9Var = (dr9) I1;
                    dr9Var.A();
                    dr9Var.getEditText().setSelection(Math.min(i, dr9Var.getEditText().length()));
                    break;
                }
                break;
            case 1:
                I1 = xk0Var != null ? hn9Var.I1(xk0Var) : null;
                if (I1 instanceof dr9) {
                    dr9 dr9Var2 = (dr9) I1;
                    dr9Var2.A();
                    dr9Var2.getEditText().setSelection(Math.min(i, dr9Var2.getEditText().length()));
                    break;
                }
                break;
            case 2:
                View I12 = hn9Var.I1(xk0Var);
                if (I12 instanceof dr9) {
                    dr9 dr9Var3 = (dr9) I12;
                    dr9Var3.A();
                    dr9Var3.getEditText().setSelection(Math.max(0, Math.min(i, dr9Var3.getEditText().length())));
                    break;
                }
                break;
            case 3:
                View I13 = hn9Var.I1(xk0Var);
                if (I13 instanceof dr9) {
                    dr9 dr9Var4 = (dr9) I13;
                    dr9Var4.A();
                    dr9Var4.getEditText().setSelection(Math.max(0, Math.min(i, dr9Var4.getEditText().length())));
                    break;
                }
                break;
            case 4:
                View I14 = hn9Var.I1(xk0Var);
                if (I14 instanceof dr9) {
                    dr9 dr9Var5 = (dr9) I14;
                    dr9Var5.A();
                    dr9Var5.getEditText().setSelection(Math.max(0, Math.min(i, dr9Var5.getEditText().length())));
                    break;
                }
                break;
            default:
                View I15 = hn9Var.I1(xk0Var);
                if (I15 instanceof dr9) {
                    dr9 dr9Var6 = (dr9) I15;
                    dr9Var6.A();
                    dr9Var6.getEditText().setSelection(Math.max(0, Math.min(i, dr9Var6.getEditText().length())));
                    break;
                }
                break;
        }
    }
}
