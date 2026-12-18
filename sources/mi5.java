// default package

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mi5 extends sm5 {
    public final /* synthetic */ rk5 U0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mi5(rk5 rk5Var, LaunchActivity launchActivity, zj5 zj5Var, ii5 ii5Var, ArrayList arrayList, bg2 bg2Var, rk5 rk5Var2) {
        super(launchActivity, zj5Var, ii5Var, arrayList, bg2Var, rk5Var2);
        this.U0 = rk5Var;
    }

    @Override // sm5, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.U0.N4) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // sm5
    public final void g(boolean z) {
        rk5 rk5Var = this.U0;
        kj5 kj5Var = rk5Var.G1;
        zj5 zj5Var = rk5Var.I1;
        xk5 xk5Var = rk5Var.g4;
        mi5 mi5Var = rk5Var.S3;
        ii5 ii5Var = rk5Var.d4;
        rk5Var.k2 = z;
        if (rk5.u5) {
            if (z || !mi5Var.b) {
                return;
            }
            rk5Var.f4.H(rk5Var.e4, false, true);
            return;
        }
        if (z) {
            rk5Var.b2[0].d(1, false);
            mi5Var.O0[0].d(2, false);
            if (!mi5Var.b) {
                zj5Var.setVisibility(0);
                kj5Var.setVisibility(0);
            }
            rk5Var.G1(true, false);
            rk5Var.n1.requestLayout();
            if (ii5Var.getVisibility() != 0) {
                ii5Var.setVisibility(0);
                xk5Var.F(ii5Var, true);
                xk5Var.G(ii5Var, false);
            } else {
                xk5Var.F(ii5Var, true);
                rk5Var.x0(true);
            }
        } else {
            if (mi5Var.b) {
                kj5Var.setVisibility(8);
                zj5Var.setVisibility(8);
            } else {
                ii5Var.setVisibility(8);
                xk5Var.F(ii5Var, false);
            }
            if (ii5Var.getVisibility() == 0) {
                for (int i = 0; i < ii5Var.getChildCount(); i++) {
                    View childAt = ii5Var.getChildAt(i);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((wk5) childAt).setProgressToFullscreen(mi5Var.c);
                }
            }
        }
        rk5Var.z4.setVisibility(z ? 0 : 8);
        if (rk5Var.k2) {
            return;
        }
        rk5Var.x0(true);
    }

    @Override // sm5
    public final void j() {
        invalidate();
        rk5 rk5Var = this.U0;
        float f = rk5Var.M3;
        mi5 mi5Var = rk5Var.S3;
        rk5Var.I0 = cm.T0(Math.max(f, mi5Var == null ? 0.0f : mi5Var.c), 1.0f, j6c.v0(null, j6c.Sg, false), j6c.v0(null, j6c.Pg, false));
        rk5Var.b.invalidate();
        rk5Var.p1(rk5Var.M3);
    }
}
