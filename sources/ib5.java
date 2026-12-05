// default package

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ib5 extends pf5 {
    public final /* synthetic */ nd5 R0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib5(nd5 nd5Var, LaunchActivity launchActivity, vc5 vc5Var, eb5 eb5Var, ArrayList arrayList, le2 le2Var, nd5 nd5Var2) {
        super(launchActivity, vc5Var, eb5Var, arrayList, le2Var, nd5Var2);
        this.R0 = nd5Var;
    }

    @Override // pf5, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.R0.K4) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // pf5
    public final void g(boolean z) {
        nd5 nd5Var = this.R0;
        gc5 gc5Var = nd5Var.D1;
        vc5 vc5Var = nd5Var.F1;
        td5 td5Var = nd5Var.d4;
        ib5 ib5Var = nd5Var.P3;
        eb5 eb5Var = nd5Var.a4;
        nd5Var.h2 = z;
        if (nd5.r5) {
            if (z || !ib5Var.b) {
                return;
            }
            nd5Var.c4.H(nd5Var.b4, false, true);
            return;
        }
        if (z) {
            nd5Var.Y1[0].d(1, false);
            ib5Var.L0[0].d(2, false);
            if (!ib5Var.b) {
                vc5Var.setVisibility(0);
                gc5Var.setVisibility(0);
            }
            nd5Var.G1(true, false);
            nd5Var.k1.requestLayout();
            if (eb5Var.getVisibility() != 0) {
                eb5Var.setVisibility(0);
                td5Var.F(eb5Var, true);
                td5Var.G(eb5Var, false);
            } else {
                td5Var.F(eb5Var, true);
                nd5Var.y0(true);
            }
        } else {
            if (ib5Var.b) {
                gc5Var.setVisibility(8);
                vc5Var.setVisibility(8);
            } else {
                eb5Var.setVisibility(8);
                td5Var.F(eb5Var, false);
            }
            if (eb5Var.getVisibility() == 0) {
                for (int i = 0; i < eb5Var.getChildCount(); i++) {
                    View childAt = eb5Var.getChildAt(i);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((sd5) childAt).setProgressToFullscreen(ib5Var.c);
                }
            }
        }
        nd5Var.w4.setVisibility(z ? 0 : 8);
        if (nd5Var.h2) {
            return;
        }
        nd5Var.y0(true);
    }

    @Override // pf5
    public final void j() {
        invalidate();
        nd5 nd5Var = this.R0;
        float f = nd5Var.J3;
        ib5 ib5Var = nd5Var.P3;
        nd5Var.F0 = pl.S0(Math.max(f, ib5Var == null ? 0.0f : ib5Var.c), 1.0f, lvb.w0(null, lvb.ah, false), lvb.w0(null, lvb.Xg, false));
        nd5Var.b.invalidate();
        nd5Var.p1(nd5Var.J3);
    }
}
