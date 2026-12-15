// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class sy3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ vy3 c;

    public sy3(vy3 vy3Var, int i, int i2) {
        this.c = vy3Var;
        this.a = i;
        this.b = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yd2 yd2Var;
        gw1 gw1Var;
        vy3 vy3Var = this.c;
        es1 es1Var = vy3Var.I;
        if (vy3Var.n) {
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
            if (yd2Var == null || (gw1Var = vy3Var.a) == null) {
                return;
            }
            gw1Var.fb(yd2Var);
            String W12 = yd2Var.getMessageObject().W1();
            if (!l04.a(W12) && !"🍑".equals(W12) && !"⚰".equals(W12) && !yd2Var.getMessageObject().X3() && !yd2Var.getMessageObject().H2()) {
                try {
                    yd2Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            vy3Var.n(yd2Var, this.b, false, true);
        }
    }
}
