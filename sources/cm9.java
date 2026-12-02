// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ in9 b;
    public final /* synthetic */ xk0 c;

    public /* synthetic */ cm9(in9 in9Var, xk0 xk0Var, byte b) {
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
                in9Var.f3(xk0Var);
                break;
            case 1:
                View I1 = in9Var.I1(xk0Var);
                if (I1 instanceof er9) {
                    er9 er9Var = (er9) I1;
                    er9Var.A();
                    er9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 2:
                in9Var.f3(xk0Var);
                break;
            case 3:
                in9Var.e3(xk0Var, true);
                break;
            case 4:
                in9Var.e3(xk0Var, false);
                break;
            case 5:
                in9Var.e3(xk0Var, true);
                break;
            case 6:
                in9Var.f3(xk0Var);
                break;
            case 7:
                in9Var.d3(xk0Var, false);
                break;
            case 8:
                in9Var.d3(xk0Var, true);
                break;
            case 9:
                in9Var.d3(xk0Var, true);
                break;
            case 10:
                in9Var.f3(xk0Var);
                break;
            case 11:
                in9Var.e3(xk0Var, false);
                break;
            case 12:
                in9Var.d3(xk0Var, true);
                break;
            case 13:
                KeyEvent.Callback I12 = in9Var.I1(xk0Var);
                if (I12 instanceof frb) {
                    in9Var.v3.a0(0, 0, (frb) I12);
                    break;
                }
                break;
            case 14:
                KeyEvent.Callback I13 = in9Var.I1(xk0Var);
                if (I13 instanceof frb) {
                    in9Var.v3.a0(0, I13 instanceof er9 ? ((er9) I13).getEditText().length() : 0, (frb) I13);
                    break;
                }
                break;
            case 15:
                in9Var.h3(xk0Var);
                break;
            case 16:
                in9Var.f3(xk0Var);
                break;
            case 17:
                View I14 = in9Var.I1(xk0Var);
                if (!(I14 instanceof er9)) {
                    if (I14 instanceof rq9) {
                        rq9 rq9Var = (rq9) I14;
                        if (rq9Var.getGrid().getChildCount() > 0) {
                            View childAt = rq9Var.getGrid().getChildAt(0);
                            if (childAt instanceof uq9) {
                                ((uq9) childAt).a.O();
                                break;
                            }
                        }
                    }
                } else {
                    er9 er9Var2 = (er9) I14;
                    er9Var2.A();
                    er9Var2.getEditText().setSelection(er9Var2.getEditText().length());
                    break;
                }
                break;
            case 18:
                in9Var.g3(xk0Var);
                break;
            case 19:
                View I15 = in9Var.I1(xk0Var);
                if (I15 instanceof lk9) {
                    ((lk9) I15).d.O();
                    break;
                }
                break;
            case 20:
                in9Var.g3(xk0Var);
                break;
            case 21:
                View I16 = in9Var.I1(xk0Var);
                if (I16 instanceof er9) {
                    er9 er9Var3 = (er9) I16;
                    er9Var3.A();
                    er9Var3.getEditText().setSelection(0);
                    break;
                }
                break;
            case 22:
                in9Var.j5(xk0Var, "");
                break;
            case 23:
                in9Var.g3(xk0Var);
                break;
            case 24:
                View I17 = in9Var.I1(xk0Var);
                if (I17 instanceof er9) {
                    er9 er9Var4 = (er9) I17;
                    er9Var4.A();
                    er9Var4.getEditText().setSelection(0);
                    break;
                }
                break;
            case 25:
                in9Var.f3(xk0Var);
                break;
            case 26:
                in9Var.f3(xk0Var);
                break;
            case 27:
                in9Var.f3(xk0Var);
                break;
            case 28:
                in9Var.f3(xk0Var);
                break;
            default:
                in9Var.f3(xk0Var);
                break;
        }
    }
}
