// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ex9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ky9 b;
    public final /* synthetic */ mm0 c;

    public /* synthetic */ ex9(ky9 ky9Var, mm0 mm0Var, byte b) {
        this.a = b;
        this.b = ky9Var;
        this.c = mm0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mm0 mm0Var = this.c;
        ky9 ky9Var = this.b;
        switch (b) {
            case 0:
                ky9Var.g3(mm0Var);
                break;
            case 1:
                View J1 = ky9Var.J1(mm0Var);
                if (J1 instanceof g2a) {
                    g2a g2aVar = (g2a) J1;
                    g2aVar.A();
                    g2aVar.getEditText().setSelection(0);
                    break;
                }
                break;
            case 2:
                ky9Var.g3(mm0Var);
                break;
            case 3:
                ky9Var.f3(mm0Var, true);
                break;
            case 4:
                ky9Var.f3(mm0Var, false);
                break;
            case 5:
                ky9Var.f3(mm0Var, true);
                break;
            case 6:
                ky9Var.g3(mm0Var);
                break;
            case 7:
                ky9Var.e3(mm0Var, false);
                break;
            case 8:
                ky9Var.e3(mm0Var, true);
                break;
            case 9:
                ky9Var.e3(mm0Var, true);
                break;
            case 10:
                ky9Var.g3(mm0Var);
                break;
            case 11:
                ky9Var.f3(mm0Var, false);
                break;
            case 12:
                ky9Var.e3(mm0Var, true);
                break;
            case 13:
                KeyEvent.Callback J12 = ky9Var.J1(mm0Var);
                if (J12 instanceof j4c) {
                    ky9Var.z3.a0(0, 0, (j4c) J12);
                    break;
                }
                break;
            case 14:
                KeyEvent.Callback J13 = ky9Var.J1(mm0Var);
                if (J13 instanceof j4c) {
                    ky9Var.z3.a0(0, J13 instanceof g2a ? ((g2a) J13).getEditText().length() : 0, (j4c) J13);
                    break;
                }
                break;
            case 15:
                ky9Var.i3(mm0Var);
                break;
            case 16:
                ky9Var.g3(mm0Var);
                break;
            case 17:
                View J14 = ky9Var.J1(mm0Var);
                if (!(J14 instanceof g2a)) {
                    if (J14 instanceof t1a) {
                        t1a t1aVar = (t1a) J14;
                        if (t1aVar.getGrid().getChildCount() > 0) {
                            View childAt = t1aVar.getGrid().getChildAt(0);
                            if (childAt instanceof w1a) {
                                ((w1a) childAt).a.P();
                                break;
                            }
                        }
                    }
                } else {
                    g2a g2aVar2 = (g2a) J14;
                    g2aVar2.A();
                    g2aVar2.getEditText().setSelection(g2aVar2.getEditText().length());
                    break;
                }
                break;
            case 18:
                ky9Var.h3(mm0Var);
                break;
            case 19:
                View J15 = ky9Var.J1(mm0Var);
                if (J15 instanceof lv9) {
                    ((lv9) J15).d.P();
                    break;
                }
                break;
            case 20:
                ky9Var.h3(mm0Var);
                break;
            case 21:
                View J16 = ky9Var.J1(mm0Var);
                if (J16 instanceof g2a) {
                    g2a g2aVar3 = (g2a) J16;
                    g2aVar3.A();
                    g2aVar3.getEditText().setSelection(0);
                    break;
                }
                break;
            case 22:
                ky9Var.k5(mm0Var, "");
                break;
            case 23:
                ky9Var.h3(mm0Var);
                break;
            case 24:
                View J17 = ky9Var.J1(mm0Var);
                if (J17 instanceof g2a) {
                    g2a g2aVar4 = (g2a) J17;
                    g2aVar4.A();
                    g2aVar4.getEditText().setSelection(0);
                    break;
                }
                break;
            case 25:
                ky9Var.g3(mm0Var);
                break;
            case 26:
                ky9Var.g3(mm0Var);
                break;
            case 27:
                ky9Var.g3(mm0Var);
                break;
            case 28:
                ky9Var.g3(mm0Var);
                break;
            default:
                ky9Var.g3(mm0Var);
                break;
        }
    }
}
