// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ey3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ hy3 c;

    public ey3(hy3 hy3Var, int i, int i2) {
        this.c = hy3Var;
        this.a = i;
        this.b = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vd2 vd2Var;
        kw1 kw1Var;
        hy3 hy3Var = this.c;
        hs1 hs1Var = hy3Var.I;
        if (hy3Var.n) {
            int i = 0;
            while (true) {
                if (i >= hs1Var.getChildCount()) {
                    vd2Var = null;
                    break;
                }
                View childAt = hs1Var.getChildAt(i);
                if (childAt instanceof vd2) {
                    vd2Var = (vd2) childAt;
                    String W1 = vd2Var.getMessageObject().W1();
                    if (W1 == null) {
                        W1 = vd2Var.getMessageObject().k.message;
                    }
                    if (vd2Var.getPhotoImage().E() && W1 != null && vd2Var.getMessageObject().f1() == this.a) {
                        break;
                    }
                }
                i++;
            }
            if (vd2Var == null || (kw1Var = hy3Var.a) == null) {
                return;
            }
            kw1Var.ib(vd2Var);
            String W12 = vd2Var.getMessageObject().W1();
            if (!wz3.a(W12) && !"🍑".equals(W12) && !"⚰".equals(W12) && !vd2Var.getMessageObject().W3() && !vd2Var.getMessageObject().G2()) {
                try {
                    vd2Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            hy3Var.n(vd2Var, this.b, false, true);
        }
    }
}
