// default package

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class de5 extends ki5 {
    public final /* synthetic */ jg5 R0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de5(jg5 jg5Var, LaunchActivity launchActivity, rf5 rf5Var, zd5 zd5Var, ArrayList arrayList, ze2 ze2Var, jg5 jg5Var2) {
        super(launchActivity, rf5Var, zd5Var, arrayList, ze2Var, jg5Var2);
        this.R0 = jg5Var;
    }

    @Override // ki5, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.R0.K4) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // ki5
    public final void g(boolean z) {
        jg5 jg5Var = this.R0;
        bf5 bf5Var = jg5Var.D1;
        rf5 rf5Var = jg5Var.F1;
        pg5 pg5Var = jg5Var.d4;
        de5 de5Var = jg5Var.P3;
        zd5 zd5Var = jg5Var.a4;
        jg5Var.h2 = z;
        if (jg5.r5) {
            if (z || !de5Var.b) {
                return;
            }
            jg5Var.c4.H(jg5Var.b4, false, true);
            return;
        }
        if (z) {
            jg5Var.Y1[0].d(1, false);
            de5Var.L0[0].d(2, false);
            if (!de5Var.b) {
                rf5Var.setVisibility(0);
                bf5Var.setVisibility(0);
            }
            jg5Var.H1(true, false);
            jg5Var.k1.requestLayout();
            if (zd5Var.getVisibility() != 0) {
                zd5Var.setVisibility(0);
                pg5Var.F(zd5Var, true);
                pg5Var.G(zd5Var, false);
            } else {
                pg5Var.F(zd5Var, true);
                jg5Var.z0(true);
            }
        } else {
            if (de5Var.b) {
                bf5Var.setVisibility(8);
                rf5Var.setVisibility(8);
            } else {
                zd5Var.setVisibility(8);
                pg5Var.F(zd5Var, false);
            }
            if (zd5Var.getVisibility() == 0) {
                for (int i = 0; i < zd5Var.getChildCount(); i++) {
                    View childAt = zd5Var.getChildAt(i);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((og5) childAt).setProgressToFullscreen(de5Var.c);
                }
            }
        }
        jg5Var.w4.setVisibility(z ? 0 : 8);
        if (jg5Var.h2) {
            return;
        }
        jg5Var.z0(true);
    }

    @Override // ki5
    public final void j() {
        invalidate();
        jg5 jg5Var = this.R0;
        float f = jg5Var.J3;
        de5 de5Var = jg5Var.P3;
        jg5Var.F0 = bm.U0(Math.max(f, de5Var == null ? 0.0f : de5Var.c), 1.0f, p0c.v0(null, p0c.Sg, false), p0c.v0(null, p0c.Pg, false));
        jg5Var.b.invalidate();
        jg5Var.q1(jg5Var.J3);
    }
}
