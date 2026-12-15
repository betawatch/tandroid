// default package

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class od5 extends uh5 {
    public final /* synthetic */ sf5 R0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public od5(sf5 sf5Var, LaunchActivity launchActivity, bf5 bf5Var, kd5 kd5Var, ArrayList arrayList, ze2 ze2Var, sf5 sf5Var2) {
        super(launchActivity, bf5Var, kd5Var, arrayList, ze2Var, sf5Var2);
        this.R0 = sf5Var;
    }

    @Override // uh5, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.R0.K4) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // uh5
    public final void g(boolean z) {
        sf5 sf5Var = this.R0;
        me5 me5Var = sf5Var.D1;
        bf5 bf5Var = sf5Var.F1;
        yf5 yf5Var = sf5Var.d4;
        od5 od5Var = sf5Var.P3;
        kd5 kd5Var = sf5Var.a4;
        sf5Var.h2 = z;
        if (sf5.r5) {
            if (z || !od5Var.b) {
                return;
            }
            sf5Var.c4.H(sf5Var.b4, false, true);
            return;
        }
        if (z) {
            sf5Var.Y1[0].d(1, false);
            od5Var.L0[0].d(2, false);
            if (!od5Var.b) {
                bf5Var.setVisibility(0);
                me5Var.setVisibility(0);
            }
            sf5Var.G1(true, false);
            sf5Var.k1.requestLayout();
            if (kd5Var.getVisibility() != 0) {
                kd5Var.setVisibility(0);
                yf5Var.F(kd5Var, true);
                yf5Var.G(kd5Var, false);
            } else {
                yf5Var.F(kd5Var, true);
                sf5Var.y0(true);
            }
        } else {
            if (od5Var.b) {
                me5Var.setVisibility(8);
                bf5Var.setVisibility(8);
            } else {
                kd5Var.setVisibility(8);
                yf5Var.F(kd5Var, false);
            }
            if (kd5Var.getVisibility() == 0) {
                for (int i = 0; i < kd5Var.getChildCount(); i++) {
                    View childAt = kd5Var.getChildAt(i);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((xf5) childAt).setProgressToFullscreen(od5Var.c);
                }
            }
        }
        sf5Var.w4.setVisibility(z ? 0 : 8);
        if (sf5Var.h2) {
            return;
        }
        sf5Var.y0(true);
    }

    @Override // uh5
    public final void j() {
        invalidate();
        sf5 sf5Var = this.R0;
        float f = sf5Var.J3;
        od5 od5Var = sf5Var.P3;
        sf5Var.F0 = bm.T0(Math.max(f, od5Var == null ? 0.0f : od5Var.c), 1.0f, vxb.v0(null, vxb.Sg, false), vxb.v0(null, vxb.Pg, false));
        sf5Var.b.invalidate();
        sf5Var.p1(sf5Var.J3);
    }
}
