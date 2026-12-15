// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class iq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mr9 b;
    public final /* synthetic */ wl0 c;

    public /* synthetic */ iq9(mr9 mr9Var, wl0 wl0Var, byte b) {
        this.a = b;
        this.b = mr9Var;
        this.c = wl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wl0 wl0Var = this.c;
        mr9 mr9Var = this.b;
        switch (b) {
            case 0:
                mr9Var.g3(wl0Var);
                break;
            case 1:
                View J1 = mr9Var.J1(wl0Var);
                if (J1 instanceof jv9) {
                    jv9 jv9Var = (jv9) J1;
                    jv9Var.A();
                    jv9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 2:
                mr9Var.g3(wl0Var);
                break;
            case 3:
                mr9Var.f3(wl0Var, true);
                break;
            case 4:
                mr9Var.f3(wl0Var, false);
                break;
            case 5:
                mr9Var.f3(wl0Var, true);
                break;
            case 6:
                mr9Var.g3(wl0Var);
                break;
            case 7:
                mr9Var.e3(wl0Var, false);
                break;
            case 8:
                mr9Var.e3(wl0Var, true);
                break;
            case 9:
                mr9Var.e3(wl0Var, true);
                break;
            case 10:
                mr9Var.g3(wl0Var);
                break;
            case 11:
                mr9Var.f3(wl0Var, false);
                break;
            case 12:
                mr9Var.e3(wl0Var, true);
                break;
            case 13:
                KeyEvent.Callback J12 = mr9Var.J1(wl0Var);
                if (J12 instanceof iwb) {
                    mr9Var.w3.a0(0, 0, (iwb) J12);
                    break;
                }
                break;
            case 14:
                KeyEvent.Callback J13 = mr9Var.J1(wl0Var);
                if (J13 instanceof iwb) {
                    mr9Var.w3.a0(0, J13 instanceof jv9 ? ((jv9) J13).getEditText().length() : 0, (iwb) J13);
                    break;
                }
                break;
            case 15:
                mr9Var.i3(wl0Var);
                break;
            case 16:
                mr9Var.g3(wl0Var);
                break;
            case 17:
                View J14 = mr9Var.J1(wl0Var);
                if (!(J14 instanceof jv9)) {
                    if (J14 instanceof wu9) {
                        wu9 wu9Var = (wu9) J14;
                        if (wu9Var.getGrid().getChildCount() > 0) {
                            View childAt = wu9Var.getGrid().getChildAt(0);
                            if (childAt instanceof zu9) {
                                ((zu9) childAt).a.P();
                                break;
                            }
                        }
                    }
                } else {
                    jv9 jv9Var2 = (jv9) J14;
                    jv9Var2.A();
                    jv9Var2.getEditText().setSelection(jv9Var2.getEditText().length());
                    break;
                }
                break;
            case 18:
                mr9Var.h3(wl0Var);
                break;
            case 19:
                View J15 = mr9Var.J1(wl0Var);
                if (J15 instanceof oo9) {
                    ((oo9) J15).d.P();
                    break;
                }
                break;
            case 20:
                mr9Var.h3(wl0Var);
                break;
            case 21:
                View J16 = mr9Var.J1(wl0Var);
                if (J16 instanceof jv9) {
                    jv9 jv9Var3 = (jv9) J16;
                    jv9Var3.A();
                    jv9Var3.getEditText().setSelection(0);
                    break;
                }
                break;
            case 22:
                mr9Var.k5(wl0Var, "");
                break;
            case 23:
                mr9Var.h3(wl0Var);
                break;
            case 24:
                View J17 = mr9Var.J1(wl0Var);
                if (J17 instanceof jv9) {
                    jv9 jv9Var4 = (jv9) J17;
                    jv9Var4.A();
                    jv9Var4.getEditText().setSelection(0);
                    break;
                }
                break;
            case 25:
                mr9Var.g3(wl0Var);
                break;
            case 26:
                mr9Var.g3(wl0Var);
                break;
            case 27:
                mr9Var.g3(wl0Var);
                break;
            case 28:
                mr9Var.g3(wl0Var);
                break;
            default:
                mr9Var.g3(wl0Var);
                break;
        }
    }
}
