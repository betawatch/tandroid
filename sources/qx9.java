// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uy9 b;
    public final /* synthetic */ jn0 c;

    public /* synthetic */ qx9(uy9 uy9Var, jn0 jn0Var, byte b) {
        this.a = b;
        this.b = uy9Var;
        this.c = jn0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jn0 jn0Var = this.c;
        uy9 uy9Var = this.b;
        switch (b) {
            case 0:
                uy9Var.i3(jn0Var);
                break;
            case 1:
                View L1 = uy9Var.L1(jn0Var);
                if (L1 instanceof q2a) {
                    q2a q2aVar = (q2a) L1;
                    q2aVar.A();
                    q2aVar.getEditText().setSelection(0);
                    break;
                }
                break;
            case 2:
                uy9Var.i3(jn0Var);
                break;
            case 3:
                uy9Var.h3(jn0Var, true);
                break;
            case 4:
                uy9Var.h3(jn0Var, false);
                break;
            case 5:
                uy9Var.h3(jn0Var, true);
                break;
            case 6:
                uy9Var.i3(jn0Var);
                break;
            case 7:
                uy9Var.g3(jn0Var, false);
                break;
            case 8:
                uy9Var.g3(jn0Var, true);
                break;
            case 9:
                uy9Var.g3(jn0Var, true);
                break;
            case 10:
                uy9Var.i3(jn0Var);
                break;
            case 11:
                uy9Var.h3(jn0Var, false);
                break;
            case 12:
                uy9Var.g3(jn0Var, true);
                break;
            case 13:
                KeyEvent.Callback L12 = uy9Var.L1(jn0Var);
                if (L12 instanceof god) {
                    uy9Var.y3.a0(0, 0, (god) L12);
                    break;
                }
                break;
            case 14:
                KeyEvent.Callback L13 = uy9Var.L1(jn0Var);
                if (L13 instanceof god) {
                    uy9Var.y3.a0(0, L13 instanceof q2a ? ((q2a) L13).getEditText().length() : 0, (god) L13);
                    break;
                }
                break;
            case 15:
                uy9Var.k3(jn0Var);
                break;
            case 16:
                uy9Var.i3(jn0Var);
                break;
            case 17:
                View L14 = uy9Var.L1(jn0Var);
                if (!(L14 instanceof q2a)) {
                    if (L14 instanceof d2a) {
                        d2a d2aVar = (d2a) L14;
                        if (d2aVar.getGrid().getChildCount() > 0) {
                            View childAt = d2aVar.getGrid().getChildAt(0);
                            if (childAt instanceof g2a) {
                                ((g2a) childAt).a.P();
                                break;
                            }
                        }
                    }
                } else {
                    q2a q2aVar2 = (q2a) L14;
                    q2aVar2.A();
                    q2aVar2.getEditText().setSelection(q2aVar2.getEditText().length());
                    break;
                }
                break;
            case 18:
                uy9Var.j3(jn0Var);
                break;
            case 19:
                View L15 = uy9Var.L1(jn0Var);
                if (L15 instanceof xv9) {
                    ((xv9) L15).d.P();
                    break;
                }
                break;
            case 20:
                uy9Var.j3(jn0Var);
                break;
            case 21:
                View L16 = uy9Var.L1(jn0Var);
                if (L16 instanceof q2a) {
                    q2a q2aVar3 = (q2a) L16;
                    q2aVar3.A();
                    q2aVar3.getEditText().setSelection(0);
                    break;
                }
                break;
            case 22:
                uy9Var.m5(jn0Var, "");
                break;
            case 23:
                uy9Var.j3(jn0Var);
                break;
            case 24:
                View L17 = uy9Var.L1(jn0Var);
                if (L17 instanceof q2a) {
                    q2a q2aVar4 = (q2a) L17;
                    q2aVar4.A();
                    q2aVar4.getEditText().setSelection(0);
                    break;
                }
                break;
            case 25:
                uy9Var.i3(jn0Var);
                break;
            case 26:
                uy9Var.i3(jn0Var);
                break;
            case 27:
                uy9Var.i3(jn0Var);
                break;
            case 28:
                uy9Var.i3(jn0Var);
                break;
            default:
                uy9Var.i3(jn0Var);
                break;
        }
    }
}
