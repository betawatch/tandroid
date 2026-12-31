// default package

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dc5 extends jf5 {
    public final /* synthetic */ rd5 U0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc5(rd5 rd5Var, LaunchActivity launchActivity, mx mxVar, pv pvVar, ArrayList arrayList, ed2 ed2Var, rd5 rd5Var2) {
        super(launchActivity, mxVar, pvVar, arrayList, ed2Var, rd5Var2);
        this.U0 = rd5Var;
    }

    @Override // jf5, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.U0.N4) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // jf5
    public final void g(boolean z) {
        rd5 rd5Var = this.U0;
        pz0 pz0Var = rd5Var.G1;
        mx mxVar = rd5Var.I1;
        wd5 wd5Var = rd5Var.g4;
        dc5 dc5Var = rd5Var.S3;
        pv pvVar = rd5Var.d4;
        rd5Var.k2 = z;
        if (rd5.u5) {
            if (z || !dc5Var.b) {
                return;
            }
            rd5Var.f4.H(rd5Var.e4, false, true);
            return;
        }
        if (z) {
            rd5Var.b2[0].d(false, 1);
            dc5Var.O0[0].d(false, 2);
            if (!dc5Var.b) {
                mxVar.setVisibility(0);
                pz0Var.setVisibility(0);
            }
            rd5Var.H1(true, false);
            rd5Var.n1.requestLayout();
            if (pvVar.getVisibility() != 0) {
                pvVar.setVisibility(0);
                wd5Var.F(pvVar, true);
                wd5Var.G(pvVar, false);
            } else {
                wd5Var.F(pvVar, true);
                rd5Var.y0(true);
            }
        } else {
            if (dc5Var.b) {
                pz0Var.setVisibility(8);
                mxVar.setVisibility(8);
            } else {
                pvVar.setVisibility(8);
                wd5Var.F(pvVar, false);
            }
            if (pvVar.getVisibility() == 0) {
                for (int i = 0; i < pvVar.getChildCount(); i++) {
                    View childAt = pvVar.getChildAt(i);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((vd5) childAt).setProgressToFullscreen(dc5Var.c);
                }
            }
        }
        rd5Var.z4.setVisibility(z ? 0 : 8);
        if (rd5Var.k2) {
            return;
        }
        rd5Var.y0(true);
    }

    @Override // jf5
    public final void j() {
        invalidate();
        rd5 rd5Var = this.U0;
        float f = rd5Var.M3;
        dc5 dc5Var = rd5Var.S3;
        rd5Var.I0 = pm.U0(Math.max(f, dc5Var == null ? 0.0f : dc5Var.c), 1.0f, ave.v0(null, ave.Sg, false), ave.v0(null, ave.Pg, false));
        rd5Var.b.invalidate();
        rd5Var.q1(rd5Var.M3);
    }
}
