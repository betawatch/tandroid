// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn9 b;
    public final /* synthetic */ jl0 c;

    public /* synthetic */ rm9(xn9 xn9Var, jl0 jl0Var, byte b) {
        this.a = b;
        this.b = xn9Var;
        this.c = jl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jl0 jl0Var = this.c;
        xn9 xn9Var = this.b;
        switch (b) {
            case 0:
                xn9Var.g3(jl0Var);
                break;
            case 1:
                View J1 = xn9Var.J1(jl0Var);
                if (J1 instanceof tr9) {
                    tr9 tr9Var = (tr9) J1;
                    tr9Var.A();
                    tr9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 2:
                xn9Var.g3(jl0Var);
                break;
            case 3:
                xn9Var.f3(jl0Var, true);
                break;
            case 4:
                xn9Var.f3(jl0Var, false);
                break;
            case 5:
                xn9Var.f3(jl0Var, true);
                break;
            case 6:
                xn9Var.g3(jl0Var);
                break;
            case 7:
                xn9Var.e3(jl0Var, false);
                break;
            case 8:
                xn9Var.e3(jl0Var, true);
                break;
            case 9:
                xn9Var.e3(jl0Var, true);
                break;
            case 10:
                xn9Var.g3(jl0Var);
                break;
            case 11:
                xn9Var.f3(jl0Var, false);
                break;
            case 12:
                xn9Var.e3(jl0Var, true);
                break;
            case 13:
                KeyEvent.Callback J12 = xn9Var.J1(jl0Var);
                if (J12 instanceof xrb) {
                    xn9Var.v3.a0(0, 0, (xrb) J12);
                    break;
                }
                break;
            case 14:
                KeyEvent.Callback J13 = xn9Var.J1(jl0Var);
                if (J13 instanceof xrb) {
                    xn9Var.v3.a0(0, J13 instanceof tr9 ? ((tr9) J13).getEditText().length() : 0, (xrb) J13);
                    break;
                }
                break;
            case 15:
                xn9Var.i3(jl0Var);
                break;
            case 16:
                xn9Var.g3(jl0Var);
                break;
            case 17:
                View J14 = xn9Var.J1(jl0Var);
                if (!(J14 instanceof tr9)) {
                    if (J14 instanceof gr9) {
                        gr9 gr9Var = (gr9) J14;
                        if (gr9Var.getGrid().getChildCount() > 0) {
                            View childAt = gr9Var.getGrid().getChildAt(0);
                            if (childAt instanceof jr9) {
                                ((jr9) childAt).a.P();
                                break;
                            }
                        }
                    }
                } else {
                    tr9 tr9Var2 = (tr9) J14;
                    tr9Var2.A();
                    tr9Var2.getEditText().setSelection(tr9Var2.getEditText().length());
                    break;
                }
                break;
            case 18:
                xn9Var.h3(jl0Var);
                break;
            case 19:
                View J15 = xn9Var.J1(jl0Var);
                if (J15 instanceof al9) {
                    ((al9) J15).d.P();
                    break;
                }
                break;
            case 20:
                xn9Var.h3(jl0Var);
                break;
            case 21:
                View J16 = xn9Var.J1(jl0Var);
                if (J16 instanceof tr9) {
                    tr9 tr9Var3 = (tr9) J16;
                    tr9Var3.A();
                    tr9Var3.getEditText().setSelection(0);
                    break;
                }
                break;
            case 22:
                xn9Var.k5(jl0Var, "");
                break;
            case 23:
                xn9Var.h3(jl0Var);
                break;
            case 24:
                View J17 = xn9Var.J1(jl0Var);
                if (J17 instanceof tr9) {
                    tr9 tr9Var4 = (tr9) J17;
                    tr9Var4.A();
                    tr9Var4.getEditText().setSelection(0);
                    break;
                }
                break;
            case 25:
                xn9Var.g3(jl0Var);
                break;
            case 26:
                xn9Var.g3(jl0Var);
                break;
            case 27:
                xn9Var.g3(jl0Var);
                break;
            case 28:
                xn9Var.g3(jl0Var);
                break;
            default:
                xn9Var.g3(jl0Var);
                break;
        }
    }
}
