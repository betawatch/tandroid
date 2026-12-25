// default package

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pj5 extends vn5 {
    public final /* synthetic */ ul5 U0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj5(ul5 ul5Var, LaunchActivity launchActivity, dl5 dl5Var, lj5 lj5Var, ArrayList arrayList, dh2 dh2Var, ul5 ul5Var2) {
        super(launchActivity, dl5Var, lj5Var, arrayList, dh2Var, ul5Var2);
        this.U0 = ul5Var;
    }

    @Override // vn5, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.U0.N4) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // vn5
    public final void g(boolean z) {
        ul5 ul5Var = this.U0;
        nk5 nk5Var = ul5Var.G1;
        dl5 dl5Var = ul5Var.I1;
        am5 am5Var = ul5Var.g4;
        pj5 pj5Var = ul5Var.S3;
        lj5 lj5Var = ul5Var.d4;
        ul5Var.k2 = z;
        if (ul5.u5) {
            if (z || !pj5Var.b) {
                return;
            }
            ul5Var.f4.H(ul5Var.e4, false, true);
            return;
        }
        if (z) {
            ul5Var.b2[0].d(1, false);
            pj5Var.O0[0].d(2, false);
            if (!pj5Var.b) {
                dl5Var.setVisibility(0);
                nk5Var.setVisibility(0);
            }
            ul5Var.H1(true, false);
            ul5Var.n1.requestLayout();
            if (lj5Var.getVisibility() != 0) {
                lj5Var.setVisibility(0);
                am5Var.F(lj5Var, true);
                am5Var.G(lj5Var, false);
            } else {
                am5Var.F(lj5Var, true);
                ul5Var.z0(true);
            }
        } else {
            if (pj5Var.b) {
                nk5Var.setVisibility(8);
                dl5Var.setVisibility(8);
            } else {
                lj5Var.setVisibility(8);
                am5Var.F(lj5Var, false);
            }
            if (lj5Var.getVisibility() == 0) {
                for (int i = 0; i < lj5Var.getChildCount(); i++) {
                    View childAt = lj5Var.getChildAt(i);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((zl5) childAt).setProgressToFullscreen(pj5Var.c);
                }
            }
        }
        ul5Var.z4.setVisibility(z ? 0 : 8);
        if (ul5Var.k2) {
            return;
        }
        ul5Var.z0(true);
    }

    @Override // vn5
    public final void j() {
        invalidate();
        ul5 ul5Var = this.U0;
        float f = ul5Var.M3;
        pj5 pj5Var = ul5Var.S3;
        ul5Var.I0 = cn.U0(Math.max(f, pj5Var == null ? 0.0f : pj5Var.c), 1.0f, d7c.v0(null, d7c.Sg, false), d7c.v0(null, d7c.Pg, false));
        ul5Var.b.invalidate();
        ul5Var.q1(ul5Var.M3);
    }
}
