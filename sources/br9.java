// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class br9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fs9 b;
    public final /* synthetic */ nm0 c;

    public /* synthetic */ br9(fs9 fs9Var, nm0 nm0Var, byte b) {
        this.a = b;
        this.b = fs9Var;
        this.c = nm0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nm0 nm0Var = this.c;
        fs9 fs9Var = this.b;
        switch (b) {
            case 0:
                fs9Var.i3(nm0Var);
                break;
            case 1:
                View L1 = fs9Var.L1(nm0Var);
                if (L1 instanceof bw9) {
                    bw9 bw9Var = (bw9) L1;
                    bw9Var.A();
                    bw9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 2:
                fs9Var.i3(nm0Var);
                break;
            case 3:
                fs9Var.h3(nm0Var, true);
                break;
            case 4:
                fs9Var.h3(nm0Var, false);
                break;
            case 5:
                fs9Var.h3(nm0Var, true);
                break;
            case 6:
                fs9Var.i3(nm0Var);
                break;
            case 7:
                fs9Var.g3(nm0Var, false);
                break;
            case 8:
                fs9Var.g3(nm0Var, true);
                break;
            case 9:
                fs9Var.g3(nm0Var, true);
                break;
            case 10:
                fs9Var.i3(nm0Var);
                break;
            case 11:
                fs9Var.h3(nm0Var, false);
                break;
            case 12:
                fs9Var.g3(nm0Var, true);
                break;
            case 13:
                KeyEvent.Callback L12 = fs9Var.L1(nm0Var);
                if (L12 instanceof xje) {
                    fs9Var.y3.a0(0, 0, (xje) L12);
                    break;
                }
                break;
            case 14:
                KeyEvent.Callback L13 = fs9Var.L1(nm0Var);
                if (L13 instanceof xje) {
                    fs9Var.y3.a0(0, L13 instanceof bw9 ? ((bw9) L13).getEditText().length() : 0, (xje) L13);
                    break;
                }
                break;
            case 15:
                fs9Var.k3(nm0Var);
                break;
            case 16:
                fs9Var.i3(nm0Var);
                break;
            case 17:
                View L14 = fs9Var.L1(nm0Var);
                if (!(L14 instanceof bw9)) {
                    if (L14 instanceof ov9) {
                        ov9 ov9Var = (ov9) L14;
                        if (ov9Var.getGrid().getChildCount() > 0) {
                            View childAt = ov9Var.getGrid().getChildAt(0);
                            if (childAt instanceof rv9) {
                                ((rv9) childAt).a.P();
                                break;
                            }
                        }
                    }
                } else {
                    bw9 bw9Var2 = (bw9) L14;
                    bw9Var2.A();
                    bw9Var2.getEditText().setSelection(bw9Var2.getEditText().length());
                    break;
                }
                break;
            case 18:
                fs9Var.j3(nm0Var);
                break;
            case 19:
                View L15 = fs9Var.L1(nm0Var);
                if (L15 instanceof kp9) {
                    ((kp9) L15).d.P();
                    break;
                }
                break;
            case 20:
                fs9Var.j3(nm0Var);
                break;
            case 21:
                View L16 = fs9Var.L1(nm0Var);
                if (L16 instanceof bw9) {
                    bw9 bw9Var3 = (bw9) L16;
                    bw9Var3.A();
                    bw9Var3.getEditText().setSelection(0);
                    break;
                }
                break;
            case 22:
                fs9Var.m5(nm0Var, "");
                break;
            case 23:
                fs9Var.j3(nm0Var);
                break;
            case 24:
                View L17 = fs9Var.L1(nm0Var);
                if (L17 instanceof bw9) {
                    bw9 bw9Var4 = (bw9) L17;
                    bw9Var4.A();
                    bw9Var4.getEditText().setSelection(0);
                    break;
                }
                break;
            case 25:
                fs9Var.i3(nm0Var);
                break;
            case 26:
                fs9Var.i3(nm0Var);
                break;
            case 27:
                fs9Var.i3(nm0Var);
                break;
            case 28:
                fs9Var.i3(nm0Var);
                break;
            default:
                fs9Var.i3(nm0Var);
                break;
        }
    }
}
