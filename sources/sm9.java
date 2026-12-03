// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class sm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yn9 b;
    public final /* synthetic */ jl0 c;

    public /* synthetic */ sm9(yn9 yn9Var, jl0 jl0Var, byte b) {
        this.a = b;
        this.b = yn9Var;
        this.c = jl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jl0 jl0Var = this.c;
        yn9 yn9Var = this.b;
        switch (b) {
            case 0:
                yn9Var.g3(jl0Var);
                break;
            case 1:
                View J1 = yn9Var.J1(jl0Var);
                if (J1 instanceof ur9) {
                    ur9 ur9Var = (ur9) J1;
                    ur9Var.A();
                    ur9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 2:
                yn9Var.g3(jl0Var);
                break;
            case 3:
                yn9Var.f3(jl0Var, true);
                break;
            case 4:
                yn9Var.f3(jl0Var, false);
                break;
            case 5:
                yn9Var.f3(jl0Var, true);
                break;
            case 6:
                yn9Var.g3(jl0Var);
                break;
            case 7:
                yn9Var.e3(jl0Var, false);
                break;
            case 8:
                yn9Var.e3(jl0Var, true);
                break;
            case 9:
                yn9Var.e3(jl0Var, true);
                break;
            case 10:
                yn9Var.g3(jl0Var);
                break;
            case 11:
                yn9Var.f3(jl0Var, false);
                break;
            case 12:
                yn9Var.e3(jl0Var, true);
                break;
            case 13:
                KeyEvent.Callback J12 = yn9Var.J1(jl0Var);
                if (J12 instanceof yrb) {
                    yn9Var.v3.a0(0, 0, (yrb) J12);
                    break;
                }
                break;
            case 14:
                KeyEvent.Callback J13 = yn9Var.J1(jl0Var);
                if (J13 instanceof yrb) {
                    yn9Var.v3.a0(0, J13 instanceof ur9 ? ((ur9) J13).getEditText().length() : 0, (yrb) J13);
                    break;
                }
                break;
            case 15:
                yn9Var.i3(jl0Var);
                break;
            case 16:
                yn9Var.g3(jl0Var);
                break;
            case 17:
                View J14 = yn9Var.J1(jl0Var);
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
                yn9Var.h3(jl0Var);
                break;
            case 19:
                View J15 = yn9Var.J1(jl0Var);
                if (J15 instanceof bl9) {
                    ((bl9) J15).d.P();
                    break;
                }
                break;
            case 20:
                yn9Var.h3(jl0Var);
                break;
            case 21:
                View J16 = yn9Var.J1(jl0Var);
                if (J16 instanceof ur9) {
                    ur9 ur9Var3 = (ur9) J16;
                    ur9Var3.A();
                    ur9Var3.getEditText().setSelection(0);
                    break;
                }
                break;
            case 22:
                yn9Var.k5(jl0Var, "");
                break;
            case 23:
                yn9Var.h3(jl0Var);
                break;
            case 24:
                View J17 = yn9Var.J1(jl0Var);
                if (J17 instanceof ur9) {
                    ur9 ur9Var4 = (ur9) J17;
                    ur9Var4.A();
                    ur9Var4.getEditText().setSelection(0);
                    break;
                }
                break;
            case 25:
                yn9Var.g3(jl0Var);
                break;
            case 26:
                yn9Var.g3(jl0Var);
                break;
            case 27:
                yn9Var.g3(jl0Var);
                break;
            case 28:
                yn9Var.g3(jl0Var);
                break;
            default:
                yn9Var.g3(jl0Var);
                break;
        }
    }
}
