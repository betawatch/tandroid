// default package

import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jx1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ px1 b;

    public /* synthetic */ jx1(px1 px1Var, byte b) {
        this.a = b;
        this.b = px1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yw5 yw5Var;
        yw5 yw5Var2;
        byte b = this.a;
        px1 px1Var = this.b;
        switch (b) {
            case 0:
                rx1 rx1Var = px1Var.B;
                px1Var.e = new SparseIntArray();
                if (px1Var.a.isEmpty()) {
                    px1Var.n = true;
                    px1Var.n();
                    px1Var.o();
                }
                vg7 vg7Var = (vg7) rx1Var.getThemedDrawable("drawableMsgOut");
                px1Var.o = vg7Var;
                yw5Var = ((e) rx1Var).parentLayout;
                vg7Var.J = yw5Var.getMessageDrawableOutStart();
                vg7 vg7Var2 = (vg7) rx1Var.getThemedDrawable("drawableMsgOutMedia");
                px1Var.p = vg7Var2;
                yw5Var2 = ((e) rx1Var).parentLayout;
                vg7Var2.J = yw5Var2.getMessageDrawableOutMediaStart();
                px1Var.o.K = 0.0f;
                px1Var.p.K = 0.0f;
                rx1Var.vd();
                px1Var.v(0.0f);
                break;
            default:
                px1Var.o.J = null;
                px1Var.p.J = null;
                px1Var.e = null;
                if (px1Var.n) {
                    px1Var.n = false;
                    px1Var.a.clear();
                    px1Var.b.clear();
                }
                px1Var.v(1.0f);
                break;
        }
    }
}
