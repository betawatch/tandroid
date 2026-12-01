// default package

import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class nc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yc2 b;

    public /* synthetic */ nc2(yc2 yc2Var, byte b) {
        this.a = b;
        this.b = yc2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z2;
        switch (this.a) {
            case 0:
                sc2 sc2Var = this.b.fb;
                if (sc2Var != null) {
                    sc2Var.q();
                    break;
                }
                break;
            default:
                yc2 yc2Var = this.b;
                nc2 nc2Var = yc2Var.Jb;
                a87 a87Var = yc2Var.Q5;
                if (a87Var != null && (z2 = yc2Var.z2(a87Var)) != yc2Var.h3) {
                    yc2Var.h3 = z2;
                    if (z2) {
                        a87 a87Var2 = yc2Var.Q5;
                        yc2Var.Q5 = null;
                        yc2Var.z3(a87Var2, yc2Var.L, yc2Var.G, yc2Var.F, yc2Var.H, false);
                    } else {
                        gl.e3(nc2Var, 1000L);
                        yc2Var.sb = true;
                        int M = yc2Var.b7 - gl.M(91.0f);
                        yc2Var.e3 = new StaticLayout(TextUtils.ellipsize(ve6.M0(2131753951, null), ctb.H2, M, TextUtils.TruncateAt.END), ctb.H2, M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                }
                if (!yc2Var.h3) {
                    RectF rectF = yc2Var.c4;
                    yc2Var.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                    if (yc2Var.sb) {
                        gl.e3(nc2Var, 1000L);
                        break;
                    }
                } else {
                    yc2Var.invalidate();
                    yc2Var.sb = false;
                    break;
                }
                break;
        }
    }
}
