// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cw3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ fw3 c;

    public cw3(fw3 fw3Var, int i, int i2) {
        this.c = fw3Var;
        this.a = i;
        this.b = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fc2 fc2Var;
        cv1 cv1Var;
        fw3 fw3Var = this.c;
        yq1 yq1Var = fw3Var.I;
        if (fw3Var.n) {
            int i = 0;
            while (true) {
                if (i >= yq1Var.getChildCount()) {
                    fc2Var = null;
                    break;
                }
                View childAt = yq1Var.getChildAt(i);
                if (childAt instanceof fc2) {
                    fc2Var = (fc2) childAt;
                    String V1 = fc2Var.getMessageObject().V1();
                    if (V1 == null) {
                        V1 = fc2Var.getMessageObject().k.message;
                    }
                    if (fc2Var.getPhotoImage().E() && V1 != null && fc2Var.getMessageObject().e1() == this.a) {
                        break;
                    }
                }
                i++;
            }
            if (fc2Var == null || (cv1Var = fw3Var.a) == null) {
                return;
            }
            cv1Var.hb(fc2Var);
            String V12 = fc2Var.getMessageObject().V1();
            if (!vx3.a(V12) && !"🍑".equals(V12) && !"⚰".equals(V12) && !fc2Var.getMessageObject().V3() && !fc2Var.getMessageObject().F2()) {
                try {
                    fc2Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            fw3Var.n(fc2Var, this.b, false, true);
        }
    }
}
