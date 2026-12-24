// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ty3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ wy3 c;

    public ty3(wy3 wy3Var, int i, int i2) {
        this.c = wy3Var;
        this.a = i;
        this.b = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yd2 yd2Var;
        zv1 zv1Var;
        wy3 wy3Var = this.c;
        yr1 yr1Var = wy3Var.I;
        if (wy3Var.n) {
            int i = 0;
            while (true) {
                if (i >= yr1Var.getChildCount()) {
                    yd2Var = null;
                    break;
                }
                View childAt = yr1Var.getChildAt(i);
                if (childAt instanceof yd2) {
                    yd2Var = (yd2) childAt;
                    String Z1 = yd2Var.getMessageObject().Z1();
                    if (Z1 == null) {
                        Z1 = yd2Var.getMessageObject().k.message;
                    }
                    if (yd2Var.getPhotoImage().D() && Z1 != null && yd2Var.getMessageObject().i1() == this.a) {
                        break;
                    }
                }
                i++;
            }
            if (yd2Var == null || (zv1Var = wy3Var.a) == null) {
                return;
            }
            zv1Var.hb(yd2Var);
            String Z12 = yd2Var.getMessageObject().Z1();
            if (!l04.a(Z12) && !"🍑".equals(Z12) && !"⚰".equals(Z12) && !yd2Var.getMessageObject().f4() && !yd2Var.getMessageObject().L2()) {
                try {
                    yd2Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            wy3Var.n(yd2Var, this.b, false, true);
        }
    }
}
