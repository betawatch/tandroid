// default package

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class tj5 extends zn5 {
    public final /* synthetic */ yl5 U0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tj5(yl5 yl5Var, LaunchActivity launchActivity, hl5 hl5Var, pj5 pj5Var, ArrayList arrayList, fh2 fh2Var, yl5 yl5Var2) {
        super(launchActivity, hl5Var, pj5Var, arrayList, fh2Var, yl5Var2);
        this.U0 = yl5Var;
    }

    @Override // zn5, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.U0.N4) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // zn5
    public final void g(boolean z) {
        yl5 yl5Var = this.U0;
        rk5 rk5Var = yl5Var.G1;
        hl5 hl5Var = yl5Var.I1;
        em5 em5Var = yl5Var.g4;
        tj5 tj5Var = yl5Var.S3;
        pj5 pj5Var = yl5Var.d4;
        yl5Var.k2 = z;
        if (yl5.u5) {
            if (z || !tj5Var.b) {
                return;
            }
            yl5Var.f4.H(yl5Var.e4, false, true);
            return;
        }
        if (z) {
            yl5Var.b2[0].d(1, false);
            tj5Var.O0[0].d(2, false);
            if (!tj5Var.b) {
                hl5Var.setVisibility(0);
                rk5Var.setVisibility(0);
            }
            yl5Var.H1(true, false);
            yl5Var.n1.requestLayout();
            if (pj5Var.getVisibility() != 0) {
                pj5Var.setVisibility(0);
                em5Var.F(pj5Var, true);
                em5Var.G(pj5Var, false);
            } else {
                em5Var.F(pj5Var, true);
                yl5Var.z0(true);
            }
        } else {
            if (tj5Var.b) {
                rk5Var.setVisibility(8);
                hl5Var.setVisibility(8);
            } else {
                pj5Var.setVisibility(8);
                em5Var.F(pj5Var, false);
            }
            if (pj5Var.getVisibility() == 0) {
                for (int i = 0; i < pj5Var.getChildCount(); i++) {
                    View childAt = pj5Var.getChildAt(i);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((dm5) childAt).setProgressToFullscreen(tj5Var.c);
                }
            }
        }
        yl5Var.z4.setVisibility(z ? 0 : 8);
        if (yl5Var.k2) {
            return;
        }
        yl5Var.z0(true);
    }

    @Override // zn5
    public final void j() {
        invalidate();
        yl5 yl5Var = this.U0;
        float f = yl5Var.M3;
        tj5 tj5Var = yl5Var.S3;
        yl5Var.I0 = cn.U0(Math.max(f, tj5Var == null ? 0.0f : tj5Var.c), 1.0f, l8c.v0(null, l8c.Sg, false), l8c.v0(null, l8c.Pg, false));
        yl5Var.b.invalidate();
        yl5Var.q1(yl5Var.M3);
    }
}
