// default package

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class kj5 extends qn5 {
    public final /* synthetic */ pl5 U0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj5(pl5 pl5Var, LaunchActivity launchActivity, yk5 yk5Var, gj5 gj5Var, ArrayList arrayList, wg2 wg2Var, pl5 pl5Var2) {
        super(launchActivity, yk5Var, gj5Var, arrayList, wg2Var, pl5Var2);
        this.U0 = pl5Var;
    }

    @Override // qn5, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.U0.N4) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // qn5
    public final void g(boolean z) {
        pl5 pl5Var = this.U0;
        ik5 ik5Var = pl5Var.G1;
        yk5 yk5Var = pl5Var.I1;
        vl5 vl5Var = pl5Var.g4;
        kj5 kj5Var = pl5Var.S3;
        gj5 gj5Var = pl5Var.d4;
        pl5Var.k2 = z;
        if (pl5.u5) {
            if (z || !kj5Var.b) {
                return;
            }
            pl5Var.f4.H(pl5Var.e4, false, true);
            return;
        }
        if (z) {
            pl5Var.b2[0].d(1, false);
            kj5Var.O0[0].d(2, false);
            if (!kj5Var.b) {
                yk5Var.setVisibility(0);
                ik5Var.setVisibility(0);
            }
            pl5Var.H1(true, false);
            pl5Var.n1.requestLayout();
            if (gj5Var.getVisibility() != 0) {
                gj5Var.setVisibility(0);
                vl5Var.F(gj5Var, true);
                vl5Var.G(gj5Var, false);
            } else {
                vl5Var.F(gj5Var, true);
                pl5Var.z0(true);
            }
        } else {
            if (kj5Var.b) {
                ik5Var.setVisibility(8);
                yk5Var.setVisibility(8);
            } else {
                gj5Var.setVisibility(8);
                vl5Var.F(gj5Var, false);
            }
            if (gj5Var.getVisibility() == 0) {
                for (int i = 0; i < gj5Var.getChildCount(); i++) {
                    View childAt = gj5Var.getChildAt(i);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((ul5) childAt).setProgressToFullscreen(kj5Var.c);
                }
            }
        }
        pl5Var.z4.setVisibility(z ? 0 : 8);
        if (pl5Var.k2) {
            return;
        }
        pl5Var.z0(true);
    }

    @Override // qn5
    public final void j() {
        invalidate();
        pl5 pl5Var = this.U0;
        float f = pl5Var.M3;
        kj5 kj5Var = pl5Var.S3;
        pl5Var.I0 = an.U0(Math.max(f, kj5Var == null ? 0.0f : kj5Var.c), 1.0f, ord.v0(null, ord.Sg, false), ord.v0(null, ord.Pg, false));
        pl5Var.b.invalidate();
        pl5Var.q1(pl5Var.M3);
    }
}
