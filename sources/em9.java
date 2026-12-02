// default package

import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class em9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ in9 b;
    public final /* synthetic */ xk0 c;
    public final /* synthetic */ int d;

    public /* synthetic */ em9(in9 in9Var, xk0 xk0Var, int i, byte b) {
        this.a = b;
        this.b = in9Var;
        this.c = xk0Var;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View I1;
        byte b = this.a;
        int i = this.d;
        xk0 xk0Var = this.c;
        in9 in9Var = this.b;
        switch (b) {
            case 0:
                I1 = xk0Var != null ? in9Var.I1(xk0Var) : null;
                if (I1 instanceof er9) {
                    er9 er9Var = (er9) I1;
                    er9Var.A();
                    er9Var.getEditText().setSelection(Math.min(i, er9Var.getEditText().length()));
                    break;
                }
                break;
            case 1:
                I1 = xk0Var != null ? in9Var.I1(xk0Var) : null;
                if (I1 instanceof er9) {
                    er9 er9Var2 = (er9) I1;
                    er9Var2.A();
                    er9Var2.getEditText().setSelection(Math.min(i, er9Var2.getEditText().length()));
                    break;
                }
                break;
            case 2:
                View I12 = in9Var.I1(xk0Var);
                if (I12 instanceof er9) {
                    er9 er9Var3 = (er9) I12;
                    er9Var3.A();
                    er9Var3.getEditText().setSelection(Math.max(0, Math.min(i, er9Var3.getEditText().length())));
                    break;
                }
                break;
            case 3:
                View I13 = in9Var.I1(xk0Var);
                if (I13 instanceof er9) {
                    er9 er9Var4 = (er9) I13;
                    er9Var4.A();
                    er9Var4.getEditText().setSelection(Math.max(0, Math.min(i, er9Var4.getEditText().length())));
                    break;
                }
                break;
            case 4:
                View I14 = in9Var.I1(xk0Var);
                if (I14 instanceof er9) {
                    er9 er9Var5 = (er9) I14;
                    er9Var5.A();
                    er9Var5.getEditText().setSelection(Math.max(0, Math.min(i, er9Var5.getEditText().length())));
                    break;
                }
                break;
            default:
                View I15 = in9Var.I1(xk0Var);
                if (I15 instanceof er9) {
                    er9 er9Var6 = (er9) I15;
                    er9Var6.A();
                    er9Var6.getEditText().setSelection(Math.max(0, Math.min(i, er9Var6.getEditText().length())));
                    break;
                }
                break;
        }
    }
}
