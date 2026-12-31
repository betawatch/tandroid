// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class kl9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om9 b;
    public final /* synthetic */ hm0 c;

    public /* synthetic */ kl9(om9 om9Var, hm0 hm0Var, byte b) {
        this.a = b;
        this.b = om9Var;
        this.c = hm0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hm0 hm0Var = this.c;
        om9 om9Var = this.b;
        switch (b) {
            case 0:
                om9Var.i3(hm0Var);
                break;
            case 1:
                om9Var.i3(hm0Var);
                break;
            case 2:
                om9Var.h3(hm0Var, true);
                break;
            case 3:
                om9Var.h3(hm0Var, false);
                break;
            case 4:
                om9Var.h3(hm0Var, true);
                break;
            case 5:
                om9Var.i3(hm0Var);
                break;
            case 6:
                om9Var.g3(hm0Var, false);
                break;
            case 7:
                om9Var.g3(hm0Var, true);
                break;
            case 8:
                om9Var.g3(hm0Var, true);
                break;
            case 9:
                om9Var.i3(hm0Var);
                break;
            case 10:
                om9Var.h3(hm0Var, false);
                break;
            case 11:
                om9Var.g3(hm0Var, true);
                break;
            case 12:
                View L1 = om9Var.L1(hm0Var);
                if (L1 instanceof cq9) {
                    cq9 cq9Var = (cq9) L1;
                    cq9Var.A();
                    cq9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 13:
                KeyEvent.Callback L12 = om9Var.L1(hm0Var);
                if (L12 instanceof zse) {
                    om9Var.y3.a0(0, 0, (zse) L12);
                    break;
                }
                break;
            case 14:
                KeyEvent.Callback L13 = om9Var.L1(hm0Var);
                if (L13 instanceof zse) {
                    om9Var.y3.a0(0, L13 instanceof cq9 ? ((cq9) L13).getEditText().length() : 0, (zse) L13);
                    break;
                }
                break;
            case 15:
                om9Var.k3(hm0Var);
                break;
            case 16:
                om9Var.i3(hm0Var);
                break;
            case 17:
                om9Var.j3(hm0Var);
                break;
            case 18:
                View L14 = om9Var.L1(hm0Var);
                if (L14 instanceof vj9) {
                    ((vj9) L14).d.P();
                    break;
                }
                break;
            case 19:
                om9Var.j3(hm0Var);
                break;
            case 20:
                View L15 = om9Var.L1(hm0Var);
                if (!(L15 instanceof cq9)) {
                    if (L15 instanceof tp9) {
                        tp9 tp9Var = (tp9) L15;
                        if (tp9Var.getGrid().getChildCount() > 0) {
                            View childAt = tp9Var.getGrid().getChildAt(0);
                            if (childAt instanceof wp9) {
                                ((wp9) childAt).a.P();
                                break;
                            }
                        }
                    }
                } else {
                    cq9 cq9Var2 = (cq9) L15;
                    cq9Var2.A();
                    cq9Var2.getEditText().setSelection(cq9Var2.getEditText().length());
                    break;
                }
                break;
            case 21:
                View L16 = om9Var.L1(hm0Var);
                if (L16 instanceof cq9) {
                    cq9 cq9Var3 = (cq9) L16;
                    cq9Var3.A();
                    cq9Var3.getEditText().setSelection(0);
                    break;
                }
                break;
            case 22:
                om9Var.m5(hm0Var, "");
                break;
            case 23:
                om9Var.j3(hm0Var);
                break;
            case 24:
                View L17 = om9Var.L1(hm0Var);
                if (L17 instanceof cq9) {
                    cq9 cq9Var4 = (cq9) L17;
                    cq9Var4.A();
                    cq9Var4.getEditText().setSelection(0);
                    break;
                }
                break;
            case 25:
                om9Var.i3(hm0Var);
                break;
            case 26:
                om9Var.i3(hm0Var);
                break;
            case 27:
                om9Var.i3(hm0Var);
                break;
            case 28:
                om9Var.i3(hm0Var);
                break;
            default:
                om9Var.i3(hm0Var);
                break;
        }
    }
}
