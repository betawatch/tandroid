// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hn9 b;
    public final /* synthetic */ xk0 c;

    public /* synthetic */ lm9(hn9 hn9Var, xk0 xk0Var, byte b) {
        this.a = b;
        this.b = hn9Var;
        this.c = xk0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xk0 xk0Var = this.c;
        hn9 hn9Var = this.b;
        switch (b) {
            case 0:
                View I1 = hn9Var.I1(xk0Var);
                if (I1 instanceof dr9) {
                    dr9 dr9Var = (dr9) I1;
                    dr9Var.A();
                    dr9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 1:
                hn9Var.f3(xk0Var);
                break;
            case 2:
                hn9Var.f3(xk0Var);
                break;
            case 3:
                hn9Var.g3(xk0Var);
                break;
            case 4:
                hn9Var.f3(xk0Var);
                break;
            default:
                hn9Var.f3(xk0Var);
                break;
        }
    }
}
