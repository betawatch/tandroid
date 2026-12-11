// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class by3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ey3 c;

    public by3(ey3 ey3Var, int i, int i2) {
        this.c = ey3Var;
        this.a = i;
        this.b = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        td2 td2Var;
        hw1 hw1Var;
        ey3 ey3Var = this.c;
        fs1 fs1Var = ey3Var.I;
        if (ey3Var.n) {
            int i = 0;
            while (true) {
                if (i >= fs1Var.getChildCount()) {
                    td2Var = null;
                    break;
                }
                View childAt = fs1Var.getChildAt(i);
                if (childAt instanceof td2) {
                    td2Var = (td2) childAt;
                    String W1 = td2Var.getMessageObject().W1();
                    if (W1 == null) {
                        W1 = td2Var.getMessageObject().k.message;
                    }
                    if (td2Var.getPhotoImage().E() && W1 != null && td2Var.getMessageObject().f1() == this.a) {
                        break;
                    }
                }
                i++;
            }
            if (td2Var == null || (hw1Var = ey3Var.a) == null) {
                return;
            }
            hw1Var.jb(td2Var);
            String W12 = td2Var.getMessageObject().W1();
            if (!uz3.a(W12) && !"🍑".equals(W12) && !"⚰".equals(W12) && !td2Var.getMessageObject().W3() && !td2Var.getMessageObject().G2()) {
                try {
                    td2Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            ey3Var.n(td2Var, this.b, false, true);
        }
    }
}
