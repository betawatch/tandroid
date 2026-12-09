// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dp9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jq9 b;
    public final /* synthetic */ vl0 c;

    public /* synthetic */ dp9(jq9 jq9Var, vl0 vl0Var, byte b) {
        this.a = b;
        this.b = jq9Var;
        this.c = vl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vl0 vl0Var = this.c;
        jq9 jq9Var = this.b;
        switch (b) {
            case 0:
                jq9Var.g3(vl0Var);
                break;
            case 1:
                View J1 = jq9Var.J1(vl0Var);
                if (J1 instanceof fu9) {
                    fu9 fu9Var = (fu9) J1;
                    fu9Var.A();
                    fu9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 2:
                jq9Var.g3(vl0Var);
                break;
            case 3:
                jq9Var.f3(vl0Var, true);
                break;
            case 4:
                jq9Var.f3(vl0Var, false);
                break;
            case 5:
                jq9Var.f3(vl0Var, true);
                break;
            case 6:
                jq9Var.g3(vl0Var);
                break;
            case 7:
                jq9Var.e3(vl0Var, false);
                break;
            case 8:
                jq9Var.e3(vl0Var, true);
                break;
            case 9:
                jq9Var.e3(vl0Var, true);
                break;
            case 10:
                jq9Var.g3(vl0Var);
                break;
            case 11:
                jq9Var.f3(vl0Var, false);
                break;
            case 12:
                jq9Var.e3(vl0Var, true);
                break;
            case 13:
                KeyEvent.Callback J12 = jq9Var.J1(vl0Var);
                if (J12 instanceof oub) {
                    jq9Var.w3.a0(0, 0, (oub) J12);
                    break;
                }
                break;
            case 14:
                KeyEvent.Callback J13 = jq9Var.J1(vl0Var);
                if (J13 instanceof oub) {
                    jq9Var.w3.a0(0, J13 instanceof fu9 ? ((fu9) J13).getEditText().length() : 0, (oub) J13);
                    break;
                }
                break;
            case 15:
                jq9Var.i3(vl0Var);
                break;
            case 16:
                jq9Var.g3(vl0Var);
                break;
            case 17:
                View J14 = jq9Var.J1(vl0Var);
                if (!(J14 instanceof fu9)) {
                    if (J14 instanceof rt9) {
                        rt9 rt9Var = (rt9) J14;
                        if (rt9Var.getGrid().getChildCount() > 0) {
                            View childAt = rt9Var.getGrid().getChildAt(0);
                            if (childAt instanceof ut9) {
                                ((ut9) childAt).a.P();
                                break;
                            }
                        }
                    }
                } else {
                    fu9 fu9Var2 = (fu9) J14;
                    fu9Var2.A();
                    fu9Var2.getEditText().setSelection(fu9Var2.getEditText().length());
                    break;
                }
                break;
            case 18:
                jq9Var.h3(vl0Var);
                break;
            case 19:
                View J15 = jq9Var.J1(vl0Var);
                if (J15 instanceof mn9) {
                    ((mn9) J15).d.P();
                    break;
                }
                break;
            case 20:
                jq9Var.h3(vl0Var);
                break;
            case 21:
                View J16 = jq9Var.J1(vl0Var);
                if (J16 instanceof fu9) {
                    fu9 fu9Var3 = (fu9) J16;
                    fu9Var3.A();
                    fu9Var3.getEditText().setSelection(0);
                    break;
                }
                break;
            case 22:
                jq9Var.k5(vl0Var, "");
                break;
            case 23:
                jq9Var.h3(vl0Var);
                break;
            case 24:
                View J17 = jq9Var.J1(vl0Var);
                if (J17 instanceof fu9) {
                    fu9 fu9Var4 = (fu9) J17;
                    fu9Var4.A();
                    fu9Var4.getEditText().setSelection(0);
                    break;
                }
                break;
            case 25:
                jq9Var.g3(vl0Var);
                break;
            case 26:
                jq9Var.g3(vl0Var);
                break;
            case 27:
                jq9Var.g3(vl0Var);
                break;
            case 28:
                jq9Var.g3(vl0Var);
                break;
            default:
                jq9Var.g3(vl0Var);
                break;
        }
    }
}
