// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn9 b;
    public final /* synthetic */ kl0 c;

    public /* synthetic */ sm9(xn9 xn9Var, kl0 kl0Var, byte b) {
        this.a = b;
        this.b = xn9Var;
        this.c = kl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kl0 kl0Var = this.c;
        xn9 xn9Var = this.b;
        switch (b) {
            case 0:
                xn9Var.g3(kl0Var);
                break;
            case 1:
                View J1 = xn9Var.J1(kl0Var);
                if (J1 instanceof ur9) {
                    ur9 ur9Var = (ur9) J1;
                    ur9Var.A();
                    ur9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 2:
                xn9Var.g3(kl0Var);
                break;
            case 3:
                xn9Var.f3(kl0Var, true);
                break;
            case 4:
                xn9Var.f3(kl0Var, false);
                break;
            case 5:
                xn9Var.f3(kl0Var, true);
                break;
            case 6:
                xn9Var.g3(kl0Var);
                break;
            case 7:
                xn9Var.e3(kl0Var, false);
                break;
            case 8:
                xn9Var.e3(kl0Var, true);
                break;
            case 9:
                xn9Var.e3(kl0Var, true);
                break;
            case 10:
                xn9Var.g3(kl0Var);
                break;
            case 11:
                xn9Var.f3(kl0Var, false);
                break;
            case 12:
                xn9Var.e3(kl0Var, true);
                break;
            case 13:
                KeyEvent.Callback J12 = xn9Var.J1(kl0Var);
                if (J12 instanceof yrb) {
                    xn9Var.v3.a0(0, 0, (yrb) J12);
                    break;
                }
                break;
            case 14:
                KeyEvent.Callback J13 = xn9Var.J1(kl0Var);
                if (J13 instanceof yrb) {
                    xn9Var.v3.a0(0, J13 instanceof ur9 ? ((ur9) J13).getEditText().length() : 0, (yrb) J13);
                    break;
                }
                break;
            case 15:
                xn9Var.i3(kl0Var);
                break;
            case 16:
                xn9Var.g3(kl0Var);
                break;
            case 17:
                View J14 = xn9Var.J1(kl0Var);
                if (!(J14 instanceof ur9)) {
                    if (J14 instanceof hr9) {
                        hr9 hr9Var = (hr9) J14;
                        if (hr9Var.getGrid().getChildCount() > 0) {
                            View childAt = hr9Var.getGrid().getChildAt(0);
                            if (childAt instanceof kr9) {
                                ((kr9) childAt).a.P();
                                break;
                            }
                        }
                    }
                } else {
                    ur9 ur9Var2 = (ur9) J14;
                    ur9Var2.A();
                    ur9Var2.getEditText().setSelection(ur9Var2.getEditText().length());
                    break;
                }
                break;
            case 18:
                xn9Var.h3(kl0Var);
                break;
            case 19:
                View J15 = xn9Var.J1(kl0Var);
                if (J15 instanceof bl9) {
                    ((bl9) J15).d.P();
                    break;
                }
                break;
            case 20:
                xn9Var.h3(kl0Var);
                break;
            case 21:
                View J16 = xn9Var.J1(kl0Var);
                if (J16 instanceof ur9) {
                    ur9 ur9Var3 = (ur9) J16;
                    ur9Var3.A();
                    ur9Var3.getEditText().setSelection(0);
                    break;
                }
                break;
            case 22:
                xn9Var.k5(kl0Var, "");
                break;
            case 23:
                xn9Var.h3(kl0Var);
                break;
            case 24:
                View J17 = xn9Var.J1(kl0Var);
                if (J17 instanceof ur9) {
                    ur9 ur9Var4 = (ur9) J17;
                    ur9Var4.A();
                    ur9Var4.getEditText().setSelection(0);
                    break;
                }
                break;
            case 25:
                xn9Var.g3(kl0Var);
                break;
            case 26:
                xn9Var.g3(kl0Var);
                break;
            case 27:
                xn9Var.g3(kl0Var);
                break;
            case 28:
                xn9Var.g3(kl0Var);
                break;
            default:
                xn9Var.g3(kl0Var);
                break;
        }
    }
}
