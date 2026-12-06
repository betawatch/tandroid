// default package

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ob5 extends vf5 {
    public final /* synthetic */ td5 R0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ob5(td5 td5Var, LaunchActivity launchActivity, bd5 bd5Var, kb5 kb5Var, ArrayList arrayList, qe2 qe2Var, td5 td5Var2) {
        super(launchActivity, bd5Var, kb5Var, arrayList, qe2Var, td5Var2);
        this.R0 = td5Var;
    }

    @Override // vf5, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.R0.K4) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // vf5
    public final void g(boolean z) {
        td5 td5Var = this.R0;
        mc5 mc5Var = td5Var.D1;
        bd5 bd5Var = td5Var.F1;
        zd5 zd5Var = td5Var.d4;
        ob5 ob5Var = td5Var.P3;
        kb5 kb5Var = td5Var.a4;
        td5Var.h2 = z;
        if (td5.r5) {
            if (z || !ob5Var.b) {
                return;
            }
            td5Var.c4.H(td5Var.b4, false, true);
            return;
        }
        if (z) {
            td5Var.Y1[0].d(1, false);
            ob5Var.L0[0].d(2, false);
            if (!ob5Var.b) {
                bd5Var.setVisibility(0);
                mc5Var.setVisibility(0);
            }
            td5Var.G1(true, false);
            td5Var.k1.requestLayout();
            if (kb5Var.getVisibility() != 0) {
                kb5Var.setVisibility(0);
                zd5Var.F(kb5Var, true);
                zd5Var.G(kb5Var, false);
            } else {
                zd5Var.F(kb5Var, true);
                td5Var.y0(true);
            }
        } else {
            if (ob5Var.b) {
                mc5Var.setVisibility(8);
                bd5Var.setVisibility(8);
            } else {
                kb5Var.setVisibility(8);
                zd5Var.F(kb5Var, false);
            }
            if (kb5Var.getVisibility() == 0) {
                for (int i = 0; i < kb5Var.getChildCount(); i++) {
                    View childAt = kb5Var.getChildAt(i);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((yd5) childAt).setProgressToFullscreen(ob5Var.c);
                }
            }
        }
        td5Var.w4.setVisibility(z ? 0 : 8);
        if (td5Var.h2) {
            return;
        }
        td5Var.y0(true);
    }

    @Override // vf5
    public final void j() {
        invalidate();
        td5 td5Var = this.R0;
        float f = td5Var.J3;
        ob5 ob5Var = td5Var.P3;
        td5Var.F0 = ul.S0(Math.max(f, ob5Var == null ? 0.0f : ob5Var.c), 1.0f, svb.x0(null, svb.Yg, false), svb.x0(null, svb.Vg, false));
        td5Var.b.invalidate();
        td5Var.p1(td5Var.J3);
    }
}
