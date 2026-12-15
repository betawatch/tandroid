// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jr9 b;
    public final /* synthetic */ wl0 c;

    public /* synthetic */ fq9(jr9 jr9Var, wl0 wl0Var, byte b) {
        this.a = b;
        this.b = jr9Var;
        this.c = wl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wl0 wl0Var = this.c;
        jr9 jr9Var = this.b;
        switch (b) {
            case 0:
                jr9Var.g3(wl0Var);
                break;
            case 1:
                View J1 = jr9Var.J1(wl0Var);
                if (J1 instanceof fv9) {
                    fv9 fv9Var = (fv9) J1;
                    fv9Var.A();
                    fv9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 2:
                jr9Var.g3(wl0Var);
                break;
            case 3:
                jr9Var.f3(wl0Var, true);
                break;
            case 4:
                jr9Var.f3(wl0Var, false);
                break;
            case 5:
                jr9Var.f3(wl0Var, true);
                break;
            case 6:
                jr9Var.g3(wl0Var);
                break;
            case 7:
                jr9Var.e3(wl0Var, false);
                break;
            case 8:
                jr9Var.e3(wl0Var, true);
                break;
            case 9:
                jr9Var.e3(wl0Var, true);
                break;
            case 10:
                jr9Var.g3(wl0Var);
                break;
            case 11:
                jr9Var.f3(wl0Var, false);
                break;
            case 12:
                jr9Var.e3(wl0Var, true);
                break;
            case 13:
                KeyEvent.Callback J12 = jr9Var.J1(wl0Var);
                if (J12 instanceof ewb) {
                    jr9Var.w3.a0(0, 0, (ewb) J12);
                    break;
                }
                break;
            case 14:
                KeyEvent.Callback J13 = jr9Var.J1(wl0Var);
                if (J13 instanceof ewb) {
                    jr9Var.w3.a0(0, J13 instanceof fv9 ? ((fv9) J13).getEditText().length() : 0, (ewb) J13);
                    break;
                }
                break;
            case 15:
                jr9Var.i3(wl0Var);
                break;
            case 16:
                jr9Var.g3(wl0Var);
                break;
            case 17:
                View J14 = jr9Var.J1(wl0Var);
                if (!(J14 instanceof fv9)) {
                    if (J14 instanceof su9) {
                        su9 su9Var = (su9) J14;
                        if (su9Var.getGrid().getChildCount() > 0) {
                            View childAt = su9Var.getGrid().getChildAt(0);
                            if (childAt instanceof vu9) {
                                ((vu9) childAt).a.P();
                                break;
                            }
                        }
                    }
                } else {
                    fv9 fv9Var2 = (fv9) J14;
                    fv9Var2.A();
                    fv9Var2.getEditText().setSelection(fv9Var2.getEditText().length());
                    break;
                }
                break;
            case 18:
                jr9Var.h3(wl0Var);
                break;
            case 19:
                View J15 = jr9Var.J1(wl0Var);
                if (J15 instanceof lo9) {
                    ((lo9) J15).d.P();
                    break;
                }
                break;
            case 20:
                jr9Var.h3(wl0Var);
                break;
            case 21:
                View J16 = jr9Var.J1(wl0Var);
                if (J16 instanceof fv9) {
                    fv9 fv9Var3 = (fv9) J16;
                    fv9Var3.A();
                    fv9Var3.getEditText().setSelection(0);
                    break;
                }
                break;
            case 22:
                jr9Var.k5(wl0Var, "");
                break;
            case 23:
                jr9Var.h3(wl0Var);
                break;
            case 24:
                View J17 = jr9Var.J1(wl0Var);
                if (J17 instanceof fv9) {
                    fv9 fv9Var4 = (fv9) J17;
                    fv9Var4.A();
                    fv9Var4.getEditText().setSelection(0);
                    break;
                }
                break;
            case 25:
                jr9Var.g3(wl0Var);
                break;
            case 26:
                jr9Var.g3(wl0Var);
                break;
            case 27:
                jr9Var.g3(wl0Var);
                break;
            case 28:
                jr9Var.g3(wl0Var);
                break;
            default:
                jr9Var.g3(wl0Var);
                break;
        }
    }
}
