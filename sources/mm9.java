// default package

import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ in9 b;
    public final /* synthetic */ xk0 c;

    public /* synthetic */ mm9(in9 in9Var, xk0 xk0Var, byte b) {
        this.a = b;
        this.b = in9Var;
        this.c = xk0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xk0 xk0Var = this.c;
        in9 in9Var = this.b;
        switch (b) {
            case 0:
                View I1 = in9Var.I1(xk0Var);
                if (I1 instanceof er9) {
                    er9 er9Var = (er9) I1;
                    er9Var.A();
                    er9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 1:
                in9Var.f3(xk0Var);
                break;
            case 2:
                in9Var.f3(xk0Var);
                break;
            case 3:
                in9Var.g3(xk0Var);
                break;
            case 4:
                in9Var.f3(xk0Var);
                break;
            default:
                in9Var.f3(xk0Var);
                break;
        }
    }
}
