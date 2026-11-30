// default package

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class d85 extends kc5 {
    public final /* synthetic */ ha5 R0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d85(ha5 ha5Var, LaunchActivity launchActivity, q95 q95Var, z75 z75Var, ArrayList arrayList, dd2 dd2Var, ha5 ha5Var2) {
        super(launchActivity, q95Var, z75Var, arrayList, dd2Var, ha5Var2);
        this.R0 = ha5Var;
    }

    @Override // kc5, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.R0.O4) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // kc5
    public final void g(boolean z) {
        ha5 ha5Var = this.R0;
        b95 b95Var = ha5Var.H1;
        q95 q95Var = ha5Var.J1;
        na5 na5Var = ha5Var.h4;
        d85 d85Var = ha5Var.T3;
        z75 z75Var = ha5Var.e4;
        ha5Var.l2 = z;
        if (ha5.v5) {
            if (z || !d85Var.b) {
                return;
            }
            ha5Var.g4.H(ha5Var.f4, false, true);
            return;
        }
        if (z) {
            ha5Var.c2[0].d(1, false);
            d85Var.L0[0].d(2, false);
            if (!d85Var.b) {
                q95Var.setVisibility(0);
                b95Var.setVisibility(0);
            }
            ha5Var.M1(true, false);
            ha5Var.o1.requestLayout();
            if (z75Var.getVisibility() != 0) {
                z75Var.setVisibility(0);
                na5Var.F(z75Var, true);
                na5Var.G(z75Var, false);
            } else {
                na5Var.F(z75Var, true);
                ha5Var.E0(true);
            }
        } else {
            if (d85Var.b) {
                b95Var.setVisibility(8);
                q95Var.setVisibility(8);
            } else {
                z75Var.setVisibility(8);
                na5Var.F(z75Var, false);
            }
            if (z75Var.getVisibility() == 0) {
                for (int i = 0; i < z75Var.getChildCount(); i++) {
                    View childAt = z75Var.getChildAt(i);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((ma5) childAt).setProgressToFullscreen(d85Var.c);
                }
            }
        }
        ha5Var.A4.setVisibility(z ? 0 : 8);
        if (ha5Var.l2) {
            return;
        }
        ha5Var.E0(true);
    }

    @Override // kc5
    public final void j() {
        invalidate();
        ha5 ha5Var = this.R0;
        float f = ha5Var.N3;
        d85 d85Var = ha5Var.T3;
        ha5Var.H0 = gl.S0(Math.max(f, d85Var == null ? 0.0f : d85Var.c), 1.0f, pqb.w0(null, pqb.ah, false), pqb.w0(null, pqb.Xg, false));
        ha5Var.b.invalidate();
        ha5Var.v1(ha5Var.N3);
    }
}
