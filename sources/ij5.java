// default package

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ij5 extends on5 {
    public final /* synthetic */ nl5 U0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ij5(nl5 nl5Var, LaunchActivity launchActivity, wk5 wk5Var, ej5 ej5Var, ArrayList arrayList, vg2 vg2Var, nl5 nl5Var2) {
        super(launchActivity, wk5Var, ej5Var, arrayList, vg2Var, nl5Var2);
        this.U0 = nl5Var;
    }

    @Override // on5, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.U0.N4) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // on5
    public final void g(boolean z) {
        nl5 nl5Var = this.U0;
        gk5 gk5Var = nl5Var.G1;
        wk5 wk5Var = nl5Var.I1;
        tl5 tl5Var = nl5Var.g4;
        ij5 ij5Var = nl5Var.S3;
        ej5 ej5Var = nl5Var.d4;
        nl5Var.k2 = z;
        if (nl5.u5) {
            if (z || !ij5Var.b) {
                return;
            }
            nl5Var.f4.H(nl5Var.e4, false, true);
            return;
        }
        if (z) {
            nl5Var.b2[0].d(1, false);
            ij5Var.O0[0].d(2, false);
            if (!ij5Var.b) {
                wk5Var.setVisibility(0);
                gk5Var.setVisibility(0);
            }
            nl5Var.H1(true, false);
            nl5Var.n1.requestLayout();
            if (ej5Var.getVisibility() != 0) {
                ej5Var.setVisibility(0);
                tl5Var.F(ej5Var, true);
                tl5Var.G(ej5Var, false);
            } else {
                tl5Var.F(ej5Var, true);
                nl5Var.z0(true);
            }
        } else {
            if (ij5Var.b) {
                gk5Var.setVisibility(8);
                wk5Var.setVisibility(8);
            } else {
                ej5Var.setVisibility(8);
                tl5Var.F(ej5Var, false);
            }
            if (ej5Var.getVisibility() == 0) {
                for (int i = 0; i < ej5Var.getChildCount(); i++) {
                    View childAt = ej5Var.getChildAt(i);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((sl5) childAt).setProgressToFullscreen(ij5Var.c);
                }
            }
        }
        nl5Var.z4.setVisibility(z ? 0 : 8);
        if (nl5Var.k2) {
            return;
        }
        nl5Var.z0(true);
    }

    @Override // on5
    public final void j() {
        invalidate();
        nl5 nl5Var = this.U0;
        float f = nl5Var.M3;
        ij5 ij5Var = nl5Var.S3;
        nl5Var.I0 = an.U0(Math.max(f, ij5Var == null ? 0.0f : ij5Var.c), 1.0f, fqd.v0(null, fqd.Sg, false), fqd.v0(null, fqd.Pg, false));
        nl5Var.b.invalidate();
        nl5Var.q1(nl5Var.M3);
    }
}
