// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hl9 b;
    public final /* synthetic */ ml0 c;

    public /* synthetic */ bk9(hl9 hl9Var, ml0 ml0Var, byte b) {
        this.a = b;
        this.b = hl9Var;
        this.c = ml0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ml0 ml0Var = this.c;
        hl9 hl9Var = this.b;
        switch (b) {
            case 0:
                hl9Var.b3(ml0Var);
                break;
            case 1:
                View E1 = hl9Var.E1(ml0Var);
                if (E1 instanceof cp9) {
                    cp9 cp9Var = (cp9) E1;
                    cp9Var.A();
                    cp9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 2:
                hl9Var.b3(ml0Var);
                break;
            case 3:
                hl9Var.a3(ml0Var, true);
                break;
            case 4:
                hl9Var.a3(ml0Var, false);
                break;
            case 5:
                hl9Var.a3(ml0Var, true);
                break;
            case 6:
                hl9Var.b3(ml0Var);
                break;
            case 7:
                hl9Var.Z2(ml0Var, false);
                break;
            case 8:
                hl9Var.Z2(ml0Var, true);
                break;
            case 9:
                hl9Var.Z2(ml0Var, true);
                break;
            case 10:
                hl9Var.b3(ml0Var);
                break;
            case 11:
                hl9Var.a3(ml0Var, false);
                break;
            case 12:
                hl9Var.Z2(ml0Var, true);
                break;
            case 13:
                KeyEvent.Callback E12 = hl9Var.E1(ml0Var);
                if (E12 instanceof bpb) {
                    hl9Var.v3.a0(0, 0, (bpb) E12);
                    break;
                }
                break;
            case 14:
                KeyEvent.Callback E13 = hl9Var.E1(ml0Var);
                if (E13 instanceof bpb) {
                    hl9Var.v3.a0(0, E13 instanceof cp9 ? ((cp9) E13).getEditText().length() : 0, (bpb) E13);
                    break;
                }
                break;
            case 15:
                hl9Var.d3(ml0Var);
                break;
            case 16:
                hl9Var.b3(ml0Var);
                break;
            case 17:
                View E14 = hl9Var.E1(ml0Var);
                if (!(E14 instanceof cp9)) {
                    if (E14 instanceof po9) {
                        po9 po9Var = (po9) E14;
                        if (po9Var.getGrid().getChildCount() > 0) {
                            View childAt = po9Var.getGrid().getChildAt(0);
                            if (childAt instanceof so9) {
                                ((so9) childAt).a.O();
                                break;
                            }
                        }
                    }
                } else {
                    cp9 cp9Var2 = (cp9) E14;
                    cp9Var2.A();
                    cp9Var2.getEditText().setSelection(cp9Var2.getEditText().length());
                    break;
                }
                break;
            case 18:
                hl9Var.c3(ml0Var);
                break;
            case 19:
                View E15 = hl9Var.E1(ml0Var);
                if (E15 instanceof ji9) {
                    ((ji9) E15).d.O();
                    break;
                }
                break;
            case 20:
                hl9Var.c3(ml0Var);
                break;
            case 21:
                View E16 = hl9Var.E1(ml0Var);
                if (E16 instanceof cp9) {
                    cp9 cp9Var3 = (cp9) E16;
                    cp9Var3.A();
                    cp9Var3.getEditText().setSelection(0);
                    break;
                }
                break;
            case 22:
                hl9Var.f5(ml0Var, "");
                break;
            case 23:
                hl9Var.c3(ml0Var);
                break;
            case 24:
                View E17 = hl9Var.E1(ml0Var);
                if (E17 instanceof cp9) {
                    cp9 cp9Var4 = (cp9) E17;
                    cp9Var4.A();
                    cp9Var4.getEditText().setSelection(0);
                    break;
                }
                break;
            case 25:
                hl9Var.b3(ml0Var);
                break;
            case 26:
                hl9Var.b3(ml0Var);
                break;
            case 27:
                hl9Var.b3(ml0Var);
                break;
            case 28:
                hl9Var.b3(ml0Var);
                break;
            default:
                hl9Var.b3(ml0Var);
                break;
        }
    }
}
