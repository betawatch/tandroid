// default package

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class fa5 extends ne5 {
    public final /* synthetic */ jc5 R0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa5(jc5 jc5Var, LaunchActivity launchActivity, sb5 sb5Var, ba5 ba5Var, ArrayList arrayList, yd2 yd2Var, jc5 jc5Var2) {
        super(launchActivity, sb5Var, ba5Var, arrayList, yd2Var, jc5Var2);
        this.R0 = jc5Var;
    }

    @Override // ne5, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.R0.K4) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // ne5
    public final void g(boolean z) {
        jc5 jc5Var = this.R0;
        db5 db5Var = jc5Var.D1;
        sb5 sb5Var = jc5Var.F1;
        qc5 qc5Var = jc5Var.d4;
        fa5 fa5Var = jc5Var.P3;
        ba5 ba5Var = jc5Var.a4;
        jc5Var.h2 = z;
        if (jc5.r5) {
            if (z || !fa5Var.b) {
                return;
            }
            jc5Var.c4.H(jc5Var.b4, false, true);
            return;
        }
        if (z) {
            jc5Var.Y1[0].d(1, false);
            fa5Var.L0[0].d(2, false);
            if (!fa5Var.b) {
                sb5Var.setVisibility(0);
                db5Var.setVisibility(0);
            }
            jc5Var.G1(true, false);
            jc5Var.k1.requestLayout();
            if (ba5Var.getVisibility() != 0) {
                ba5Var.setVisibility(0);
                qc5Var.F(ba5Var, true);
                qc5Var.G(ba5Var, false);
            } else {
                qc5Var.F(ba5Var, true);
                jc5Var.y0(true);
            }
        } else {
            if (fa5Var.b) {
                db5Var.setVisibility(8);
                sb5Var.setVisibility(8);
            } else {
                ba5Var.setVisibility(8);
                qc5Var.F(ba5Var, false);
            }
            if (ba5Var.getVisibility() == 0) {
                for (int i = 0; i < ba5Var.getChildCount(); i++) {
                    View childAt = ba5Var.getChildAt(i);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((pc5) childAt).setProgressToFullscreen(fa5Var.c);
                }
            }
        }
        jc5Var.w4.setVisibility(z ? 0 : 8);
        if (jc5Var.h2) {
            return;
        }
        jc5Var.y0(true);
    }

    @Override // ne5
    public final void j() {
        invalidate();
        jc5 jc5Var = this.R0;
        float f = jc5Var.J3;
        fa5 fa5Var = jc5Var.P3;
        jc5Var.F0 = gl.S0(Math.max(f, fa5Var == null ? 0.0f : fa5Var.c), 1.0f, ctb.w0(null, ctb.ah, false), ctb.w0(null, ctb.Xg, false));
        jc5Var.b.invalidate();
        jc5Var.p1(jc5Var.J3);
    }
}
