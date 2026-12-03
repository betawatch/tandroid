// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class tx3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ wx3 c;

    public tx3(wx3 wx3Var, int i, int i2) {
        this.c = wx3Var;
        this.a = i;
        this.b = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ld2 ld2Var;
        bw1 bw1Var;
        wx3 wx3Var = this.c;
        wr1 wr1Var = wx3Var.I;
        if (wx3Var.n) {
            int i = 0;
            while (true) {
                if (i >= wr1Var.getChildCount()) {
                    ld2Var = null;
                    break;
                }
                View childAt = wr1Var.getChildAt(i);
                if (childAt instanceof ld2) {
                    ld2Var = (ld2) childAt;
                    String V1 = ld2Var.getMessageObject().V1();
                    if (V1 == null) {
                        V1 = ld2Var.getMessageObject().k.message;
                    }
                    if (ld2Var.getPhotoImage().E() && V1 != null && ld2Var.getMessageObject().e1() == this.a) {
                        break;
                    }
                }
                i++;
            }
            if (ld2Var == null || (bw1Var = wx3Var.a) == null) {
                return;
            }
            bw1Var.ib(ld2Var);
            String V12 = ld2Var.getMessageObject().V1();
            if (!mz3.a(V12) && !"🍑".equals(V12) && !"⚰".equals(V12) && !ld2Var.getMessageObject().V3() && !ld2Var.getMessageObject().F2()) {
                try {
                    ld2Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            wx3Var.n(ld2Var, this.b, false, true);
        }
    }
}
