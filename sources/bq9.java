// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gr9 b;
    public final /* synthetic */ wl0 c;

    public /* synthetic */ bq9(gr9 gr9Var, wl0 wl0Var, byte b) {
        this.a = b;
        this.b = gr9Var;
        this.c = wl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wl0 wl0Var = this.c;
        gr9 gr9Var = this.b;
        switch (b) {
            case 0:
                gr9Var.g3(wl0Var);
                break;
            case 1:
                View J1 = gr9Var.J1(wl0Var);
                if (J1 instanceof cv9) {
                    cv9 cv9Var = (cv9) J1;
                    cv9Var.A();
                    cv9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 2:
                gr9Var.g3(wl0Var);
                break;
            case 3:
                gr9Var.f3(wl0Var, true);
                break;
            case 4:
                gr9Var.f3(wl0Var, false);
                break;
            case 5:
                gr9Var.f3(wl0Var, true);
                break;
            case 6:
                gr9Var.g3(wl0Var);
                break;
            case 7:
                gr9Var.e3(wl0Var, false);
                break;
            case 8:
                gr9Var.e3(wl0Var, true);
                break;
            case 9:
                gr9Var.e3(wl0Var, true);
                break;
            case 10:
                gr9Var.g3(wl0Var);
                break;
            case 11:
                gr9Var.f3(wl0Var, false);
                break;
            case 12:
                gr9Var.e3(wl0Var, true);
                break;
            case 13:
                KeyEvent.Callback J12 = gr9Var.J1(wl0Var);
                if (J12 instanceof xvb) {
                    gr9Var.w3.a0(0, 0, (xvb) J12);
                    break;
                }
                break;
            case 14:
                KeyEvent.Callback J13 = gr9Var.J1(wl0Var);
                if (J13 instanceof xvb) {
                    gr9Var.w3.a0(0, J13 instanceof cv9 ? ((cv9) J13).getEditText().length() : 0, (xvb) J13);
                    break;
                }
                break;
            case 15:
                gr9Var.i3(wl0Var);
                break;
            case 16:
                gr9Var.g3(wl0Var);
                break;
            case 17:
                View J14 = gr9Var.J1(wl0Var);
                if (!(J14 instanceof cv9)) {
                    if (J14 instanceof pu9) {
                        pu9 pu9Var = (pu9) J14;
                        if (pu9Var.getGrid().getChildCount() > 0) {
                            View childAt = pu9Var.getGrid().getChildAt(0);
                            if (childAt instanceof su9) {
                                ((su9) childAt).a.P();
                                break;
                            }
                        }
                    }
                } else {
                    cv9 cv9Var2 = (cv9) J14;
                    cv9Var2.A();
                    cv9Var2.getEditText().setSelection(cv9Var2.getEditText().length());
                    break;
                }
                break;
            case 18:
                gr9Var.h3(wl0Var);
                break;
            case 19:
                View J15 = gr9Var.J1(wl0Var);
                if (J15 instanceof io9) {
                    ((io9) J15).d.P();
                    break;
                }
                break;
            case 20:
                gr9Var.h3(wl0Var);
                break;
            case 21:
                View J16 = gr9Var.J1(wl0Var);
                if (J16 instanceof cv9) {
                    cv9 cv9Var3 = (cv9) J16;
                    cv9Var3.A();
                    cv9Var3.getEditText().setSelection(0);
                    break;
                }
                break;
            case 22:
                gr9Var.k5(wl0Var, "");
                break;
            case 23:
                gr9Var.h3(wl0Var);
                break;
            case 24:
                View J17 = gr9Var.J1(wl0Var);
                if (J17 instanceof cv9) {
                    cv9 cv9Var4 = (cv9) J17;
                    cv9Var4.A();
                    cv9Var4.getEditText().setSelection(0);
                    break;
                }
                break;
            case 25:
                gr9Var.g3(wl0Var);
                break;
            case 26:
                gr9Var.g3(wl0Var);
                break;
            case 27:
                gr9Var.g3(wl0Var);
                break;
            case 28:
                gr9Var.g3(wl0Var);
                break;
            default:
                gr9Var.g3(wl0Var);
                break;
        }
    }
}
