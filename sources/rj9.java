// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xk9 b;
    public final /* synthetic */ mk0 c;

    public /* synthetic */ rj9(xk9 xk9Var, mk0 mk0Var, byte b) {
        this.a = b;
        this.b = xk9Var;
        this.c = mk0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mk0 mk0Var = this.c;
        xk9 xk9Var = this.b;
        switch (b) {
            case 0:
                xk9Var.c3(mk0Var);
                break;
            case 1:
                View F1 = xk9Var.F1(mk0Var);
                if (F1 instanceof so9) {
                    so9 so9Var = (so9) F1;
                    so9Var.A();
                    so9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 2:
                xk9Var.c3(mk0Var);
                break;
            case 3:
                xk9Var.b3(mk0Var, true);
                break;
            case 4:
                xk9Var.b3(mk0Var, false);
                break;
            case 5:
                xk9Var.b3(mk0Var, true);
                break;
            case 6:
                xk9Var.c3(mk0Var);
                break;
            case 7:
                xk9Var.a3(mk0Var, false);
                break;
            case 8:
                xk9Var.a3(mk0Var, true);
                break;
            case 9:
                xk9Var.a3(mk0Var, true);
                break;
            case 10:
                xk9Var.c3(mk0Var);
                break;
            case 11:
                xk9Var.b3(mk0Var, false);
                break;
            case 12:
                xk9Var.a3(mk0Var, true);
                break;
            case 13:
                KeyEvent.Callback F12 = xk9Var.F1(mk0Var);
                if (F12 instanceof pob) {
                    xk9Var.v3.a0(0, 0, (pob) F12);
                    break;
                }
                break;
            case 14:
                KeyEvent.Callback F13 = xk9Var.F1(mk0Var);
                if (F13 instanceof pob) {
                    xk9Var.v3.a0(0, F13 instanceof so9 ? ((so9) F13).getEditText().length() : 0, (pob) F13);
                    break;
                }
                break;
            case 15:
                xk9Var.e3(mk0Var);
                break;
            case 16:
                xk9Var.c3(mk0Var);
                break;
            case 17:
                View F14 = xk9Var.F1(mk0Var);
                if (!(F14 instanceof so9)) {
                    if (F14 instanceof fo9) {
                        fo9 fo9Var = (fo9) F14;
                        if (fo9Var.getGrid().getChildCount() > 0) {
                            View childAt = fo9Var.getGrid().getChildAt(0);
                            if (childAt instanceof io9) {
                                ((io9) childAt).a.O();
                                break;
                            }
                        }
                    }
                } else {
                    so9 so9Var2 = (so9) F14;
                    so9Var2.A();
                    so9Var2.getEditText().setSelection(so9Var2.getEditText().length());
                    break;
                }
                break;
            case 18:
                xk9Var.d3(mk0Var);
                break;
            case 19:
                View F15 = xk9Var.F1(mk0Var);
                if (F15 instanceof ai9) {
                    ((ai9) F15).d.O();
                    break;
                }
                break;
            case 20:
                xk9Var.d3(mk0Var);
                break;
            case 21:
                View F16 = xk9Var.F1(mk0Var);
                if (F16 instanceof so9) {
                    so9 so9Var3 = (so9) F16;
                    so9Var3.A();
                    so9Var3.getEditText().setSelection(0);
                    break;
                }
                break;
            case 22:
                xk9Var.g5(mk0Var, "");
                break;
            case 23:
                xk9Var.d3(mk0Var);
                break;
            case 24:
                View F17 = xk9Var.F1(mk0Var);
                if (F17 instanceof so9) {
                    so9 so9Var4 = (so9) F17;
                    so9Var4.A();
                    so9Var4.getEditText().setSelection(0);
                    break;
                }
                break;
            case 25:
                xk9Var.c3(mk0Var);
                break;
            case 26:
                xk9Var.c3(mk0Var);
                break;
            case 27:
                xk9Var.c3(mk0Var);
                break;
            case 28:
                xk9Var.c3(mk0Var);
                break;
            default:
                xk9Var.c3(mk0Var);
                break;
        }
    }
}
