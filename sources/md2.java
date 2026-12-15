// default package

import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class md2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yd2 b;

    public /* synthetic */ md2(yd2 yd2Var, byte b) {
        this.a = b;
        this.b = yd2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean y2;
        switch (this.a) {
            case 0:
                sd2 sd2Var = this.b.kb;
                if (sd2Var != null) {
                    sd2Var.u();
                    break;
                }
                break;
            default:
                yd2 yd2Var = this.b;
                md2 md2Var = yd2Var.Ob;
                xa7 xa7Var = yd2Var.T5;
                if (xa7Var != null && (y2 = yd2Var.y2(xa7Var)) != yd2Var.k3) {
                    yd2Var.k3 = y2;
                    if (y2) {
                        xa7 xa7Var2 = yd2Var.T5;
                        yd2Var.T5 = null;
                        yd2Var.A3(xa7Var2, yd2Var.K, yd2Var.F, yd2Var.E, yd2Var.G, false);
                    } else {
                        bm.g3(md2Var, 1000L);
                        yd2Var.xb = true;
                        int M = yd2Var.g7 - bm.M(91.0f);
                        yd2Var.h3 = new StaticLayout(TextUtils.ellipsize(fi6.M0(2131753951, null), vxb.B2, M, TextUtils.TruncateAt.END), vxb.B2, M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                }
                if (!yd2Var.k3) {
                    RectF rectF = yd2Var.f4;
                    yd2Var.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                    if (yd2Var.xb) {
                        bm.g3(md2Var, 1000L);
                        break;
                    }
                } else {
                    yd2Var.invalidate();
                    yd2Var.xb = false;
                    break;
                }
                break;
        }
    }
}
