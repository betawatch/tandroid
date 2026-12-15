// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class py3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ sy3 c;

    public py3(sy3 sy3Var, int i, int i2) {
        this.c = sy3Var;
        this.a = i;
        this.b = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yd2 yd2Var;
        gw1 gw1Var;
        sy3 sy3Var = this.c;
        es1 es1Var = sy3Var.I;
        if (sy3Var.n) {
            int i = 0;
            while (true) {
                if (i >= es1Var.getChildCount()) {
                    yd2Var = null;
                    break;
                }
                View childAt = es1Var.getChildAt(i);
                if (childAt instanceof yd2) {
                    yd2Var = (yd2) childAt;
                    String W1 = yd2Var.getMessageObject().W1();
                    if (W1 == null) {
                        W1 = yd2Var.getMessageObject().k.message;
                    }
                    if (yd2Var.getPhotoImage().E() && W1 != null && yd2Var.getMessageObject().f1() == this.a) {
                        break;
                    }
                }
                i++;
            }
            if (yd2Var == null || (gw1Var = sy3Var.a) == null) {
                return;
            }
            gw1Var.fb(yd2Var);
            String W12 = yd2Var.getMessageObject().W1();
            if (!i04.a(W12) && !"🍑".equals(W12) && !"⚰".equals(W12) && !yd2Var.getMessageObject().X3() && !yd2Var.getMessageObject().H2()) {
                try {
                    yd2Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            sy3Var.n(yd2Var, this.b, false, true);
        }
    }
}
