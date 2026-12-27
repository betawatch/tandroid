// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class py9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uz9 b;
    public final /* synthetic */ jn0 c;

    public /* synthetic */ py9(uz9 uz9Var, jn0 jn0Var, byte b) {
        this.a = b;
        this.b = uz9Var;
        this.c = jn0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jn0 jn0Var = this.c;
        uz9 uz9Var = this.b;
        switch (b) {
            case 0:
                uz9Var.i3(jn0Var);
                break;
            case 1:
                View L1 = uz9Var.L1(jn0Var);
                if (L1 instanceof p3a) {
                    p3a p3aVar = (p3a) L1;
                    p3aVar.A();
                    p3aVar.getEditText().setSelection(0);
                    break;
                }
                break;
            case 2:
                uz9Var.i3(jn0Var);
                break;
            case 3:
                uz9Var.h3(jn0Var, true);
                break;
            case 4:
                uz9Var.h3(jn0Var, false);
                break;
            case 5:
                uz9Var.h3(jn0Var, true);
                break;
            case 6:
                uz9Var.i3(jn0Var);
                break;
            case 7:
                uz9Var.g3(jn0Var, false);
                break;
            case 8:
                uz9Var.g3(jn0Var, true);
                break;
            case 9:
                uz9Var.g3(jn0Var, true);
                break;
            case 10:
                uz9Var.i3(jn0Var);
                break;
            case 11:
                uz9Var.h3(jn0Var, false);
                break;
            case 12:
                uz9Var.g3(jn0Var, true);
                break;
            case 13:
                KeyEvent.Callback L12 = uz9Var.L1(jn0Var);
                if (L12 instanceof ppd) {
                    uz9Var.y3.a0(0, 0, (ppd) L12);
                    break;
                }
                break;
            case 14:
                KeyEvent.Callback L13 = uz9Var.L1(jn0Var);
                if (L13 instanceof ppd) {
                    uz9Var.y3.a0(0, L13 instanceof p3a ? ((p3a) L13).getEditText().length() : 0, (ppd) L13);
                    break;
                }
                break;
            case 15:
                uz9Var.k3(jn0Var);
                break;
            case 16:
                uz9Var.i3(jn0Var);
                break;
            case 17:
                View L14 = uz9Var.L1(jn0Var);
                if (!(L14 instanceof p3a)) {
                    if (L14 instanceof c3a) {
                        c3a c3aVar = (c3a) L14;
                        if (c3aVar.getGrid().getChildCount() > 0) {
                            View childAt = c3aVar.getGrid().getChildAt(0);
                            if (childAt instanceof f3a) {
                                ((f3a) childAt).a.P();
                                break;
                            }
                        }
                    }
                } else {
                    p3a p3aVar2 = (p3a) L14;
                    p3aVar2.A();
                    p3aVar2.getEditText().setSelection(p3aVar2.getEditText().length());
                    break;
                }
                break;
            case 18:
                uz9Var.j3(jn0Var);
                break;
            case 19:
                View L15 = uz9Var.L1(jn0Var);
                if (L15 instanceof ww9) {
                    ((ww9) L15).d.P();
                    break;
                }
                break;
            case 20:
                uz9Var.j3(jn0Var);
                break;
            case 21:
                View L16 = uz9Var.L1(jn0Var);
                if (L16 instanceof p3a) {
                    p3a p3aVar3 = (p3a) L16;
                    p3aVar3.A();
                    p3aVar3.getEditText().setSelection(0);
                    break;
                }
                break;
            case 22:
                uz9Var.m5(jn0Var, "");
                break;
            case 23:
                uz9Var.j3(jn0Var);
                break;
            case 24:
                View L17 = uz9Var.L1(jn0Var);
                if (L17 instanceof p3a) {
                    p3a p3aVar4 = (p3a) L17;
                    p3aVar4.A();
                    p3aVar4.getEditText().setSelection(0);
                    break;
                }
                break;
            case 25:
                uz9Var.i3(jn0Var);
                break;
            case 26:
                uz9Var.i3(jn0Var);
                break;
            case 27:
                uz9Var.i3(jn0Var);
                break;
            case 28:
                uz9Var.i3(jn0Var);
                break;
            default:
                uz9Var.i3(jn0Var);
                break;
        }
    }
}
