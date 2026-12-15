// default package

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class td5 extends zh5 {
    public final /* synthetic */ xf5 R0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td5(xf5 xf5Var, LaunchActivity launchActivity, gf5 gf5Var, pd5 pd5Var, ArrayList arrayList, ze2 ze2Var, xf5 xf5Var2) {
        super(launchActivity, gf5Var, pd5Var, arrayList, ze2Var, xf5Var2);
        this.R0 = xf5Var;
    }

    @Override // zh5, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.R0.K4) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // zh5
    public final void g(boolean z) {
        xf5 xf5Var = this.R0;
        re5 re5Var = xf5Var.D1;
        gf5 gf5Var = xf5Var.F1;
        dg5 dg5Var = xf5Var.d4;
        td5 td5Var = xf5Var.P3;
        pd5 pd5Var = xf5Var.a4;
        xf5Var.h2 = z;
        if (xf5.r5) {
            if (z || !td5Var.b) {
                return;
            }
            xf5Var.c4.H(xf5Var.b4, false, true);
            return;
        }
        if (z) {
            xf5Var.Y1[0].d(1, false);
            td5Var.L0[0].d(2, false);
            if (!td5Var.b) {
                gf5Var.setVisibility(0);
                re5Var.setVisibility(0);
            }
            xf5Var.G1(true, false);
            xf5Var.k1.requestLayout();
            if (pd5Var.getVisibility() != 0) {
                pd5Var.setVisibility(0);
                dg5Var.F(pd5Var, true);
                dg5Var.G(pd5Var, false);
            } else {
                dg5Var.F(pd5Var, true);
                xf5Var.y0(true);
            }
        } else {
            if (td5Var.b) {
                re5Var.setVisibility(8);
                gf5Var.setVisibility(8);
            } else {
                pd5Var.setVisibility(8);
                dg5Var.F(pd5Var, false);
            }
            if (pd5Var.getVisibility() == 0) {
                for (int i = 0; i < pd5Var.getChildCount(); i++) {
                    View childAt = pd5Var.getChildAt(i);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((cg5) childAt).setProgressToFullscreen(td5Var.c);
                }
            }
        }
        xf5Var.w4.setVisibility(z ? 0 : 8);
        if (xf5Var.h2) {
            return;
        }
        xf5Var.y0(true);
    }

    @Override // zh5
    public final void j() {
        invalidate();
        xf5 xf5Var = this.R0;
        float f = xf5Var.J3;
        td5 td5Var = xf5Var.P3;
        xf5Var.F0 = bm.T0(Math.max(f, td5Var == null ? 0.0f : td5Var.c), 1.0f, gyb.v0(null, gyb.Sg, false), gyb.v0(null, gyb.Pg, false));
        xf5Var.b.invalidate();
        xf5Var.p1(xf5Var.J3);
    }
}
