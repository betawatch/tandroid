// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ry3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ uy3 c;

    public ry3(uy3 uy3Var, int i, int i2) {
        this.c = uy3Var;
        this.a = i;
        this.b = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yd2 yd2Var;
        gw1 gw1Var;
        uy3 uy3Var = this.c;
        es1 es1Var = uy3Var.I;
        if (uy3Var.n) {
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
            if (yd2Var == null || (gw1Var = uy3Var.a) == null) {
                return;
            }
            gw1Var.fb(yd2Var);
            String W12 = yd2Var.getMessageObject().W1();
            if (!k04.a(W12) && !"🍑".equals(W12) && !"⚰".equals(W12) && !yd2Var.getMessageObject().X3() && !yd2Var.getMessageObject().H2()) {
                try {
                    yd2Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            uy3Var.n(yd2Var, this.b, false, true);
        }
    }
}
