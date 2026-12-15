// default package

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class rd5 extends xh5 {
    public final /* synthetic */ vf5 R0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd5(vf5 vf5Var, LaunchActivity launchActivity, ef5 ef5Var, nd5 nd5Var, ArrayList arrayList, ze2 ze2Var, vf5 vf5Var2) {
        super(launchActivity, ef5Var, nd5Var, arrayList, ze2Var, vf5Var2);
        this.R0 = vf5Var;
    }

    @Override // xh5, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.R0.K4) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // xh5
    public final void g(boolean z) {
        vf5 vf5Var = this.R0;
        pe5 pe5Var = vf5Var.D1;
        ef5 ef5Var = vf5Var.F1;
        bg5 bg5Var = vf5Var.d4;
        rd5 rd5Var = vf5Var.P3;
        nd5 nd5Var = vf5Var.a4;
        vf5Var.h2 = z;
        if (vf5.r5) {
            if (z || !rd5Var.b) {
                return;
            }
            vf5Var.c4.H(vf5Var.b4, false, true);
            return;
        }
        if (z) {
            vf5Var.Y1[0].d(1, false);
            rd5Var.L0[0].d(2, false);
            if (!rd5Var.b) {
                ef5Var.setVisibility(0);
                pe5Var.setVisibility(0);
            }
            vf5Var.G1(true, false);
            vf5Var.k1.requestLayout();
            if (nd5Var.getVisibility() != 0) {
                nd5Var.setVisibility(0);
                bg5Var.F(nd5Var, true);
                bg5Var.G(nd5Var, false);
            } else {
                bg5Var.F(nd5Var, true);
                vf5Var.y0(true);
            }
        } else {
            if (rd5Var.b) {
                pe5Var.setVisibility(8);
                ef5Var.setVisibility(8);
            } else {
                nd5Var.setVisibility(8);
                bg5Var.F(nd5Var, false);
            }
            if (nd5Var.getVisibility() == 0) {
                for (int i = 0; i < nd5Var.getChildCount(); i++) {
                    View childAt = nd5Var.getChildAt(i);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((ag5) childAt).setProgressToFullscreen(rd5Var.c);
                }
            }
        }
        vf5Var.w4.setVisibility(z ? 0 : 8);
        if (vf5Var.h2) {
            return;
        }
        vf5Var.y0(true);
    }

    @Override // xh5
    public final void j() {
        invalidate();
        vf5 vf5Var = this.R0;
        float f = vf5Var.J3;
        rd5 rd5Var = vf5Var.P3;
        vf5Var.F0 = bm.T0(Math.max(f, rd5Var == null ? 0.0f : rd5Var.c), 1.0f, eyb.v0(null, eyb.Sg, false), eyb.v0(null, eyb.Pg, false));
        vf5Var.b.invalidate();
        vf5Var.p1(vf5Var.J3);
    }
}
