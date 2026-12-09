// default package

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class tc5 extends zg5 {
    public final /* synthetic */ xe5 R0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc5(xe5 xe5Var, LaunchActivity launchActivity, ge5 ge5Var, pc5 pc5Var, ArrayList arrayList, ue2 ue2Var, xe5 xe5Var2) {
        super(launchActivity, ge5Var, pc5Var, arrayList, ue2Var, xe5Var2);
        this.R0 = xe5Var;
    }

    @Override // zg5, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.R0.K4) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // zg5
    public final void g(boolean z) {
        xe5 xe5Var = this.R0;
        rd5 rd5Var = xe5Var.D1;
        ge5 ge5Var = xe5Var.F1;
        df5 df5Var = xe5Var.d4;
        tc5 tc5Var = xe5Var.P3;
        pc5 pc5Var = xe5Var.a4;
        xe5Var.h2 = z;
        if (xe5.r5) {
            if (z || !tc5Var.b) {
                return;
            }
            xe5Var.c4.H(xe5Var.b4, false, true);
            return;
        }
        if (z) {
            xe5Var.Y1[0].d(1, false);
            tc5Var.L0[0].d(2, false);
            if (!tc5Var.b) {
                ge5Var.setVisibility(0);
                rd5Var.setVisibility(0);
            }
            xe5Var.G1(true, false);
            xe5Var.k1.requestLayout();
            if (pc5Var.getVisibility() != 0) {
                pc5Var.setVisibility(0);
                df5Var.F(pc5Var, true);
                df5Var.G(pc5Var, false);
            } else {
                df5Var.F(pc5Var, true);
                xe5Var.y0(true);
            }
        } else {
            if (tc5Var.b) {
                rd5Var.setVisibility(8);
                ge5Var.setVisibility(8);
            } else {
                pc5Var.setVisibility(8);
                df5Var.F(pc5Var, false);
            }
            if (pc5Var.getVisibility() == 0) {
                for (int i = 0; i < pc5Var.getChildCount(); i++) {
                    View childAt = pc5Var.getChildAt(i);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((cf5) childAt).setProgressToFullscreen(tc5Var.c);
                }
            }
        }
        xe5Var.w4.setVisibility(z ? 0 : 8);
        if (xe5Var.h2) {
            return;
        }
        xe5Var.y0(true);
    }

    @Override // zg5
    public final void j() {
        invalidate();
        xe5 xe5Var = this.R0;
        float f = xe5Var.J3;
        tc5 tc5Var = xe5Var.P3;
        xe5Var.F0 = bm.T0(Math.max(f, tc5Var == null ? 0.0f : tc5Var.c), 1.0f, nwb.x0(null, nwb.Yg, false), nwb.x0(null, nwb.Vg, false));
        xe5Var.b.invalidate();
        xe5Var.p1(xe5Var.J3);
    }
}
