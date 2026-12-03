// default package

import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ux3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ xx3 c;

    public ux3(xx3 xx3Var, int i, int i2) {
        this.c = xx3Var;
        this.a = i;
        this.b = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        md2 md2Var;
        cw1 cw1Var;
        xx3 xx3Var = this.c;
        xr1 xr1Var = xx3Var.I;
        if (xx3Var.n) {
            int i = 0;
            while (true) {
                if (i >= xr1Var.getChildCount()) {
                    md2Var = null;
                    break;
                }
                View childAt = xr1Var.getChildAt(i);
                if (childAt instanceof md2) {
                    md2Var = (md2) childAt;
                    String W1 = md2Var.getMessageObject().W1();
                    if (W1 == null) {
                        W1 = md2Var.getMessageObject().k.message;
                    }
                    if (md2Var.getPhotoImage().E() && W1 != null && md2Var.getMessageObject().f1() == this.a) {
                        break;
                    }
                }
                i++;
            }
            if (md2Var == null || (cw1Var = xx3Var.a) == null) {
                return;
            }
            cw1Var.ib(md2Var);
            String W12 = md2Var.getMessageObject().W1();
            if (!nz3.a(W12) && !"🍑".equals(W12) && !"⚰".equals(W12) && !md2Var.getMessageObject().W3() && !md2Var.getMessageObject().G2()) {
                try {
                    md2Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            xx3Var.n(md2Var, this.b, false, true);
        }
    }
}
