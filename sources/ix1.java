// default package

import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ix1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ox1 b;

    public /* synthetic */ ix1(ox1 ox1Var, byte b) {
        this.a = b;
        this.b = ox1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ww5 ww5Var;
        ww5 ww5Var2;
        byte b = this.a;
        ox1 ox1Var = this.b;
        switch (b) {
            case 0:
                qx1 qx1Var = ox1Var.B;
                ox1Var.e = new SparseIntArray();
                if (ox1Var.a.isEmpty()) {
                    ox1Var.n = true;
                    ox1Var.n();
                    ox1Var.o();
                }
                hg7 hg7Var = (hg7) qx1Var.getThemedDrawable("drawableMsgOut");
                ox1Var.o = hg7Var;
                ww5Var = ((e) qx1Var).parentLayout;
                hg7Var.J = ww5Var.getMessageDrawableOutStart();
                hg7 hg7Var2 = (hg7) qx1Var.getThemedDrawable("drawableMsgOutMedia");
                ox1Var.p = hg7Var2;
                ww5Var2 = ((e) qx1Var).parentLayout;
                hg7Var2.J = ww5Var2.getMessageDrawableOutMediaStart();
                ox1Var.o.K = 0.0f;
                ox1Var.p.K = 0.0f;
                qx1Var.vd();
                ox1Var.v(0.0f);
                break;
            default:
                ox1Var.o.J = null;
                ox1Var.p.J = null;
                ox1Var.e = null;
                if (ox1Var.n) {
                    ox1Var.n = false;
                    ox1Var.a.clear();
                    ox1Var.b.clear();
                }
                ox1Var.v(1.0f);
                break;
        }
    }
}
